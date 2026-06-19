package entidades;

import tda.ILista;
import tda.Lista;

/*
 * Representa a un profesional registrado en la plataforma.
 *
 * Estructuras propias utilizadas (sin java.util):
 *
 *   PILA (arreglo manual):
 *     CambioPerfil[] pilaCambios con indice topePila.
 *     push = pilaCambios[++topePila] = cambio
 *     pop  = pilaCambios[topePila--]
 *
 *   ARBOL GENERAL de habilidades:
 *     El campo 'habilidades' apunta a la raiz. Habilidad es autoreferencial
 *     y usa el TDA Lista propio para sus hijos.
 */
public class Usuario {

    private String id;
    private String nombre;
    private String email;
    private String especialidad;

    // Raiz del arbol general de habilidades del usuario
    private Habilidad habilidades;

    // PILA LIFO implementada con arreglo manual (sin Stack de java.util)
    private CambioPerfil[] pilaCambios;
    private int topePila;
    private static final int CAPACIDAD_PILA = 20;

    public Usuario(String id, String nombre, String email, String especialidad) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID no puede ser nulo o vacio.");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacio.");
        if (email == null || email.trim().isEmpty())
            throw new IllegalArgumentException("El email no puede ser nulo o vacio.");
        if (especialidad == null || especialidad.trim().isEmpty())
            throw new IllegalArgumentException("La especialidad no puede ser nula o vacia.");

        this.id           = id.trim();
        this.nombre       = nombre.trim();
        this.email        = email.trim();
        this.especialidad = especialidad.trim();
        this.habilidades  = null;
        this.pilaCambios  = new CambioPerfil[CAPACIDAD_PILA];
        this.topePila     = -1; // pila vacia: tope en -1
    }

    public void registrar() {
        System.out.println("[Sistema] Usuario registrado: " + id + " - " + nombre);
    }

    /*
     * Modifica un campo del perfil y apila el cambio para poder deshacerlo.
     * Push: pilaCambios[++topePila] = nuevo CambioPerfil
     */
    public void editarPerfil(String campo, String valor) {
        if (campo == null || campo.trim().isEmpty())
            throw new IllegalArgumentException("El campo no puede ser nulo o vacio.");
        if (valor == null)
            throw new IllegalArgumentException("El valor no puede ser nulo.");

        String valorPrevio;
        switch (campo.trim().toLowerCase()) {
            case "email":
                valorPrevio = this.email;
                this.email  = valor.trim();
                break;
            case "especialidad":
                valorPrevio       = this.especialidad;
                this.especialidad = valor.trim();
                break;
            case "nombre":
                valorPrevio = this.nombre;
                this.nombre = valor.trim();
                break;
            default:
                throw new IllegalArgumentException("Campo no reconocido: " + campo);
        }

        if (topePila < pilaCambios.length - 1) {
            pilaCambios[++topePila] = new CambioPerfil(campo.trim().toLowerCase(), valorPrevio, valor.trim());
        }
        System.out.println("[Perfil] Campo '" + campo + "' actualizado en " + id);
    }

    /*
     * Deshace el ultimo cambio de perfil.
     * Pop: lee pilaCambios[topePila] y decrementa topePila.
     */
    public void deshacerCambio() {
        if (topePila < 0) throw new IllegalStateException("No hay cambios para deshacer.");

        CambioPerfil ultimo = pilaCambios[topePila--]; // POP
        switch (ultimo.getCampo()) {
            case "email":        this.email        = ultimo.getValorAnterior(); break;
            case "especialidad": this.especialidad = ultimo.getValorAnterior(); break;
            case "nombre":       this.nombre       = ultimo.getValorAnterior(); break;
        }
        System.out.println("[Deshacer] Campo '" + ultimo.getCampo() + "' revertido a: " + ultimo.getValorAnterior());
    }

    /*
     * Establece la habilidad raiz del arbol personal del usuario.
     */
    public void agregarHabilidad(Habilidad h) {
        agregarHabilidad(h, null);
    }

    /*
     * Agrega una habilidad al arbol. Si no hay raiz, la establece como raiz.
     * Si se indica un nombrePadre, busca ese nodo con DFS y agrega como hijo.
     */
    public void agregarHabilidad(Habilidad h, String nombrePadre) {
        if (habilidades == null) {
            habilidades = h;
        } else {
            Habilidad padre = habilidades.buscar(nombrePadre);
            if (padre == null)
                throw new IllegalArgumentException("No se encontro la habilidad padre: " + nombrePadre);
            padre.agregarHijo(h);
        }
    }

    /*
     * Retorna la raiz del arbol de habilidades del usuario.
     */
    public Habilidad getHabilidades() { return habilidades; }

    /*
     * Retorna todos los nombres de habilidades como ILista (recorrido DFS).
     * Usa el TDA Lista propio, sin ArrayList de java.util.
     */
    public ILista<String> listarHabilidades() {
        ILista<String> lista = new Lista<>();
        if (habilidades != null) recolectarNombres(habilidades, lista);
        return lista;
    }

    /*
     * Recorre el arbol en profundidad acumulando nombres en la lista.
     * Iteracion por indice sobre ILista (sin for-each de Java).
     */
    private void recolectarNombres(Habilidad nodo, ILista<String> acumulador) {
        acumulador.agregar(nodo.getNombre());
        ILista<Habilidad> hijos = nodo.getHijos();
        for (int i = 0; i < hijos.longitud(); i++) {
            recolectarNombres(hijos.obtener(i), acumulador);
        }
    }

    // --- Getters ---
    public String    getId()              { return id; }
    public String    getNombre()          { return nombre; }
    public String    getEmail()           { return email; }
    public String    getEspecialidad()    { return especialidad; }
    public Habilidad getRaizHabilidades() { return habilidades; }

    @Override
    public String toString() {
        return "[Usuario] id=" + id + " | nombre=" + nombre
                + " | email=" + email + " | especialidad=" + especialidad;
    }
}
