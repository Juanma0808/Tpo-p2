package model;

import tda.Lista;

/*
 * Nodo del arbol general de habilidades tecnicas de un usuario.
 *
 * ESTRUCTURA: Arbol general (no binario, N hijos por nodo)
 *
 * La clase es AUTOREFERENCIAL: cada nodo conoce a su padre y a su lista
 * de hijos, formando la estructura de arbol sin necesidad de una clase
 * contenedora. La raiz del arbol se almacena directamente en Usuario.
 *
 * La lista de hijos usa el TDA Lista propio (no ArrayList de Java).
 *
 * La busqueda dentro del arbol se realiza con DFS recursivo (buscar()).
 */
public class Habilidad {

    // Nombre de la habilidad o categoria (ej: "Java", "Desarrollo", "Cloud")
    private String nombre;

    // Nivel de la habilidad (ej: "Basico", "Intermedio", "Avanzado")
    private String nivel;

    // Referencia al nodo padre — null si este nodo es la raiz del arbol
    private Habilidad padre;

    /*
     * Lista de habilidades hijas — implementada con TDA Lista propio.
     * Cada hijo puede tener a su vez su propia lista de hijos,
     * formando la estructura de arbol general.
     */
    private Lista<Habilidad> hijos;

    /*
     * Crea un nodo habilidad con nombre y nivel.
     *
     * @param nombre Nombre de la habilidad. No puede ser null.
     * @param nivel  Nivel o clasificacion. No puede ser null.
     */
    public Habilidad(String nombre, String nivel) {
        if (nombre == null)
            throw new IllegalArgumentException("El nombre de la habilidad no puede ser nulo.");
        if (nivel == null)
            throw new IllegalArgumentException("El nivel no puede ser nulo.");

        this.nombre = nombre.trim();
        this.nivel  = nivel.trim();
        this.padre  = null;
        this.hijos  = new Lista<>(); // lista enlazada propia, sin ArrayList
    }

    /*
     * Agrega una habilidad hija a este nodo y establece el vinculo padre-hijo.
     *
     * @param hijo La habilidad hija. No puede ser null.
     */
    public void agregarHijo(Habilidad hijo) {
        if (hijo == null)
            throw new IllegalArgumentException("El hijo no puede ser nulo.");
        hijo.padre = this;       // vinculo hijo → padre
        hijos.agregar(hijo);     // usamos el TDA Lista propio
    }

    /*
     * Busca una habilidad por nombre bajando por el arbol (DFS recursivo).
     * Primero me fijo si soy yo; si no, le pregunto a cada hijo.
     */
    public Habilidad buscar(String nombre) {
        if (this.nombre.equalsIgnoreCase(nombre)) return this; // soy el que buscaban

        // me meto en cada hijo a ver si lo encuentra el o alguno de sus descendientes
        for (int i = 0; i < hijos.longitud(); i++) {
            Habilidad encontrado = hijos.obtener(i).buscar(nombre);
            if (encontrado != null) return encontrado;
        }
        return null; // no esta en esta rama
    }

    /*
     * Indica si el nodo es una hoja del arbol (no tiene hijos).
     */
    public boolean esHoja() { return hijos.estaVacia(); }

    // --- Getters ---
    public String           getNombre() { return nombre; }
    public String           getNivel()  { return nivel; }
    public Habilidad        getPadre()  { return padre; }
    public Lista<Habilidad> getHijos()  { return hijos; } // retorna TDA Lista propio

    @Override
    public String toString() {
        return "Habilidad{nombre='" + nombre + "', nivel='" + nivel + "'}";
    }
}
