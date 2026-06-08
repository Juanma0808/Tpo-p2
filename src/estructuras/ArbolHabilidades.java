package estructuras;

import entidades.Habilidad;
import java.util.List;

/**
 * Árbol general que organiza las habilidades técnicas de forma jerárquica.
 * Cada nodo puede tener N hijos (árbol no binario).
 *
 * Ejemplo de jerarquía:
 *   Tecnología → Desarrollo → Java → Spring
 *                           → Python → Django
 *            → Infraestructura → Cloud
 *                              → DevOps
 *            → Datos → SQL
 *                    → ML
 *                    → ETL
 *
 * NOTA: Requiere que la clase Habilidad esté definida en el paquete entidades.
 */
public class ArbolHabilidades {

    // Raíz del árbol (nodo superior de la jerarquía)
    private Habilidad raiz;

    /**
     * Inserta una nueva habilidad como hija de un nodo padre existente.
     *
     * @param padre    Nodo padre bajo el cual se insertará la habilidad.
     * @param h        La habilidad a insertar.
     */
    public void insertarHijo(Habilidad padre, Habilidad h) {
        // TODO: implementar en la siguiente etapa
        throw new UnsupportedOperationException("insertarHijo() aún no implementado.");
    }

    /**
     * Busca una habilidad por nombre dentro del árbol.
     *
     * @param nombre Nombre de la habilidad a buscar.
     * @return La habilidad encontrada, o null si no existe.
     */
    public Habilidad buscarPorNombre(String nombre) {
        // TODO: implementar en la siguiente etapa (recorrido DFS/BFS)
        throw new UnsupportedOperationException("buscarPorNombre() aún no implementado.");
    }

    /**
     * Lista todas las habilidades pertenecientes a una categoría raíz dada.
     *
     * @param categoria Nombre de la categoría (ej: "Desarrollo").
     * @return Lista de habilidades dentro de esa categoría.
     */
    public List<Habilidad> listarCategoria(String categoria) {
        // TODO: implementar en la siguiente etapa
        throw new UnsupportedOperationException("listarCategoria() aún no implementado.");
    }

    /**
     * Muestra el árbol completo por consola con indentación visual.
     */
    public void mostrarArbol() {
        // TODO: implementar en la siguiente etapa (recorrido recursivo)
        throw new UnsupportedOperationException("mostrarArbol() aún no implementado.");
    }

    public Habilidad getRaiz() { return raiz; }
    public void setRaiz(Habilidad raiz) { this.raiz = raiz; }
}