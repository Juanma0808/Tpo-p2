package entidades;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un profesional registrado en la plataforma.
 * Contiene su información, árbol de habilidades (raíz) y
 * una pila de historial de cambios implementada manualmente.
 */
public class Usuario {

    private String id;
    private String nombre;
    private String email;
    private String especialidad;

    // Raíz del árbol de habilidades (null si no tiene habilidades)
    private Habilidad habilidades;

    // --- Pila LIFO de cambios de perfil (implementación manual con arreglo) ---
    private CambioPerfil[] pilaCambios;
    private int topePila;
    private static final int CAPACIDAD_PILA = 20;

    public Usuario(String id, String nombre, String email, String especialidad) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID no puede ser nulo o vacío.");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío.");
        if (email == null || email.trim().isEmpty())
            throw new IllegalArgumentException("El email no puede ser nulo o vacío.");
        if (especialidad == null || especialidad.trim().isEmpty())
            throw new IllegalArgumentException("La especialidad no puede ser nula o vacía.");

        this.id          = id.trim();
        this.nombre      = nombre.trim();
        this.email       = email.trim();
        this.especialidad = especialidad.trim();
        this.habilidades = null;
        this.pilaCambios = new CambioPerfil[CAPACIDAD_PILA];
        this.topePila    = -1;
    }

    public void registrar() {
        System.out.println("[Sistema] Usuario registrado: " + id + " - " + nombre);
    }

    /**
     * Modifica un campo del perfil y apila el cambio para poder deshacerlo.
     */
    public void editarPerfil(String campo, String valor) {
        if (campo == null || campo.trim().isEmpty())
            throw new IllegalArgumentException("El campo no puede ser nulo o vacío.");
        if (valor == null)
            throw new IllegalArgumentException("El valor no puede ser nulo.");

        String valorPrevio;
        switch (campo.trim().toLowerCase()) {
            case "email":
                valorPrevio = this.email;
                this.email = valor.trim();
                break;
            case "especialidad":
                valorPrevio = this.especialidad;
                this.especialidad = valor.trim();
                break;
            case "nombre":
                valorPrevio = this.nombre;
                this.nombre = valor.trim();
                break;
            default:
                throw new IllegalArgumentException("Campo no reconocido: " + campo);
        }

        // Apilamos el cambio (push)
        if (topePila < pilaCambios.length - 1) {
            pilaCambios[++topePila] = new CambioPerfil(campo.trim().toLowerCase(), valorPrevio, valor.trim());
        }
        System.out.println("[Perfil] Campo '" + campo + "' actualizado en " + id);
    }

    /**
     * Deshace el último cambio de perfil (pop de la pila).
     */
    public void deshacerCambio() {
        if (topePila < 0) throw new IllegalStateException("No hay cambios para deshacer.");

        // Pop: tomamos el tope y decrementamos
        CambioPerfil ultimo = pilaCambios[topePila--];
        switch (ultimo.getCampo()) {
            case "email":        this.email = ultimo.getValorAnterior(); break;
            case "especialidad": this.especialidad = ultimo.getValorAnterior(); break;
            case "nombre":       this.nombre = ultimo.getValorAnterior(); break;
        }
        System.out.println("[Deshacer] Campo '" + ultimo.getCampo() + "' revertido a: " + ultimo.getValorAnterior());
    }

    /**
     * Establece la habilidad raíz del árbol (un solo argumento).
     * Equivalente a agregarHabilidad(h, null).
     */
    public void agregarHabilidad(Habilidad h) {
        agregarHabilidad(h, null);
    }

    /**
     * Agrega una habilidad al árbol. Si no hay raíz, la establece como raíz.
     * De lo contrario, la agrega como hija del nodo con el nombre dado.
     *
     * @param h           Habilidad a agregar.
     * @param nombrePadre Nombre del nodo padre, o null para establecer como raíz.
     */
    public void agregarHabilidad(Habilidad h, String nombrePadre) {
        if (habilidades == null) {
            habilidades = h;
        } else {
            Habilidad padre = habilidades.buscar(nombrePadre);
            if (padre == null)
                throw new IllegalArgumentException("No se encontró la habilidad padre: " + nombrePadre);
            padre.agregarHijo(h);
        }
    }

    /**
     * Retorna la raíz del árbol de habilidades.
     * Usá .buscar(), .getNombre(), .getHijos() sobre el resultado.
     */
    public Habilidad getHabilidades() {
        return habilidades;
    }

    /** Retorna todos los nombres de habilidades como lista (recorrido DFS). */
    public List<String> listarHabilidades() {
        List<String> lista = new ArrayList<>();
        if (habilidades != null) recolectarNombres(habilidades, lista);
        return lista;
    }

    // Recorre el árbol en profundidad y acumula nombres
    private void recolectarNombres(Habilidad nodo, List<String> acumulador) {
        acumulador.add(nodo.getNombre());
        for (Habilidad hijo : nodo.getHijos()) recolectarNombres(hijo, acumulador);
    }

    // --- Getters ---
    public String getId()             { return id; }
    public String getNombre()         { return nombre; }
    public String getEmail()          { return email; }
    public String getEspecialidad()   { return especialidad; }
    public Habilidad getRaizHabilidades() { return habilidades; }

    @Override
    public String toString() {
        return "[Usuario] id=" + id + " | nombre=" + nombre + " | email=" + email + " | especialidad=" + especialidad;
    }
}
