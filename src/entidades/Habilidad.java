package entidades;

import java.util.ArrayList;
import java.util.List;

/*
 * Nodo del arbol general de habilidades tecnicas de un usuario.
 */
public class Habilidad {

    private String nombre;
    private String nivel;
    private Habilidad padre;
    private List<Habilidad> hijos;

    public Habilidad(String nombre, String nivel) {
        if (nombre == null)
            throw new IllegalArgumentException("El nombre de la habilidad no puede ser nulo o vacio.");
        if (nivel == null)
            throw new IllegalArgumentException("El nivel no puede ser nulo o vacio.");

        this.nombre = nombre.trim();
        this.nivel  = nivel.trim();
        this.padre  = null;           // null hasta que se inserte en el arbol
        this.hijos  = new ArrayList<>(); // lista vacia: nodo hoja al crearse
    }

    /*
     * Agrega una habilidad hija a este nodo.
     */
    public void agregarHijo(Habilidad hijo) {
        if (hijo == null)
            throw new IllegalArgumentException("El hijo no puede ser nulo.");
        hijo.padre = this;
        this.hijos.add(hijo);
    }

    /*
     * Busca una habilidad por nombre dentro del subarbol usando DFS recursivo.
     */
    
    public Habilidad buscar(String nombre) {
        if (this.nombre.equalsIgnoreCase(nombre)) return this;

        for (Habilidad hijo : hijos) {
            Habilidad encontrado = hijo.buscar(nombre);
            if (encontrado != null) return encontrado;
        }

        return null;
    }

    /*
     * Indica si el nodo es una hoja del arbol (no tiene hijos).
     */
    public boolean esHoja() { return hijos.isEmpty(); }

    public String          getNombre() { return nombre; }
    public String          getNivel()  { return nivel; }
    public Habilidad       getPadre()  { return padre; }
    public List<Habilidad> getHijos()  { return hijos; }

    @Override
    public String toString() {
        return "Habilidad{nombre='" + nombre + "', nivel='" + nivel + "'}";
    }
}
