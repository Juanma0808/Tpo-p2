package entidades;

import java.util.ArrayList;
import java.util.List;

/**
 * Nodo del arbol general de habilidades tecnicas de un usuario.
 *
 * ESTRUCTURA: Arbol general (no binario, N hijos por nodo)
 *
 * La clase es AUTOREFERENCIAL: cada nodo conoce a su padre y a su lista
 * de hijos, formando la estructura de arbol sin necesidad de una clase
 * contenedora. La raiz del arbol se almacena directamente en Usuario.
 *
 * Ejemplo de jerarquia para un usuario con especialidad Backend:
 *
 *   Tecnologia  (raiz, almacenada en usuario.habilidades)
 *   ├── Desarrollo
 *   │   ├── Java
 *   │   │   └── Spring
 *   │   └── Python
 *   │       └── Django
 *   └── Datos
 *       ├── SQL
 *       └── ML
 *
 * La busqueda dentro del arbol se realiza con DFS recursivo (buscar()).
 */
public class Habilidad {

    // Nombre de la habilidad o categoria (ej: "Java", "Desarrollo", "Cloud")
    private String nombre;

    // Nivel de la habilidad (ej: "Basico", "Intermedio", "Avanzado", o categoria)
    private String nivel;

    // Referencia al nodo padre — null si este nodo es la raiz del arbol
    private Habilidad padre;

    // Lista de habilidades hijas (subcategorias o habilidades concretas)
    // Esta lista ES el arbol: cada hijo puede tener sus propios hijos
    private List<Habilidad> hijos;

    /**
     * Crea un nodo habilidad con nombre y nivel.
     *
     * @param nombre Nombre de la habilidad. No puede ser null ni vacio.
     * @param nivel  Nivel o clasificacion. No puede ser null ni vacio.
     * @throws IllegalArgumentException si algun parametro es invalido.
     */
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

    /**
     * Agrega una habilidad hija a este nodo.
     *
     * Establece el vinculo bidireccional:
     *  - El hijo queda agregado a la lista de hijos de este nodo.
     *  - El hijo conoce a este nodo como su padre.
     *
     * @param hijo La habilidad hija. No puede ser null.
     * @throws IllegalArgumentException si el hijo es null.
     */
    public void agregarHijo(Habilidad hijo) {
        if (hijo == null)
            throw new IllegalArgumentException("El hijo no puede ser nulo.");
        hijo.padre = this; // vinculo hijo → padre
        this.hijos.add(hijo);
    }

    /**
     * Busca una habilidad por nombre dentro del subarbol usando DFS recursivo.
     *
     * RECORRIDO DFS (Depth First Search - Busqueda en Profundidad):
     *  1. Compara el nodo actual con el nombre buscado.
     *  2. Si no coincide, recurre sobre cada hijo en orden.
     *  3. Si un hijo devuelve un resultado no nulo, lo propaga hacia arriba.
     *  4. Si ningun hijo lo encontro, retorna null.
     *
     * Complejidad: O(n) donde n es la cantidad total de nodos del arbol.
     *
     * @param nombre Nombre a buscar (no distingue mayusculas/minusculas).
     * @return El nodo Habilidad encontrado, o null si no existe.
     */
    public Habilidad buscar(String nombre) {
        // Caso base: este nodo es el que buscamos
        if (this.nombre.equalsIgnoreCase(nombre)) return this;

        // Recorrido recursivo DFS sobre cada hijo
        for (Habilidad hijo : hijos) {
            Habilidad encontrado = hijo.buscar(nombre);
            if (encontrado != null) return encontrado; // propagamos el resultado
        }

        // No encontrado en este subarbol
        return null;
    }

    /**
     * Indica si el nodo es una hoja del arbol (no tiene hijos).
     * Las hojas representan habilidades concretas, no categorias.
     */
    public boolean esHoja() { return hijos.isEmpty(); }

    // --- Getters ---
    public String          getNombre() { return nombre; }
    public String          getNivel()  { return nivel; }
    public Habilidad       getPadre()  { return padre; }
    public List<Habilidad> getHijos()  { return hijos; }

    @Override
    public String toString() {
        return "Habilidad{nombre='" + nombre + "', nivel='" + nivel + "'}";
    }
}
