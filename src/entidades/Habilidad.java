package entidades;

import java.util.ArrayList;
import java.util.List;

/**
 * Nodo del ArbolHabilidades. Representa una habilidad o categoría técnica.
 * Cada nodo puede tener N hijos (árbol general, no binario).
 * Se auto-referencia para construir la estructura padre-hijo.
 */
public class Habilidad {

    // Nombre de la habilidad o categoría (ej: "Java", "Desarrollo", "Cloud")
    private String nombre;

    // Nodo padre en el árbol (null si es la raíz)
    private Habilidad padre;

    // Lista de habilidades hijas (subcategorías)
    private List<Habilidad> hijos;

    /**
     * Constructor de un nodo de habilidad.
     *
     * @param nombre Nombre de la habilidad. No puede ser null ni vacío.
     * @throws IllegalArgumentException si el nombre es inválido.
     */
    public Habilidad(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la habilidad no puede ser nulo o vacío.");
        }
        this.nombre = nombre.trim();
        this.padre = null;
        this.hijos = new ArrayList<>();
    }

    /**
     * Agrega una habilidad hija a este nodo.
     *
     * @param hijo La habilidad hija. No puede ser null.
     */
    public void agregarHijo(Habilidad hijo) {
        if (hijo == null) {
            throw new IllegalArgumentException("El hijo no puede ser nulo.");
        }
        hijo.padre = this; // Establecemos la referencia al padre
        this.hijos.add(hijo);
    }

    /** Retorna true si el nodo no tiene hijos (es una hoja del árbol). */
    public boolean esHoja() {
        return hijos.isEmpty();
    }

    // --- Getters ---
    public String getNombre() { return nombre; }
    public Habilidad getPadre() { return padre; }
    public List<Habilidad> getHijos() { return hijos; }

    @Override
    public String toString() {
        return "Habilidad{" + nombre + "}";
    }
}