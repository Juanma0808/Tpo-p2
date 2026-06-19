package tda;

/*
 * Contrato del TDA Grafo no dirigido.
 * Los vertices son de tipo T y las aristas son bidireccionales.
 */
public interface IGrafo<T> {

    // Agrega un vertice al grafo si no existe.
    void agregarVertice(T vertice);

    // Indica si un vertice pertenece al grafo.
    boolean existeVertice(T vertice);

    // Crea una arista bidireccional entre dos vertices.
    void conectar(T v1, T v2);

    // Indica si dos vertices estan conectados directamente.
    boolean estanConectados(T v1, T v2);

    // Elimina un vertice y todas sus aristas.
    void eliminarVertice(T vertice);

    // Retorna los vertices adyacentes (vecinos directos) de un vertice.
    Lista<T> adyacentes(T vertice);

    // Cantidad de vertices del grafo.
    int cantidadVertices();

    // Grado de separacion (camino minimo) entre dos vertices con BFS.
    // Retorna -1 si no existe camino.
    int gradoSeparacion(T origen, T destino);
}
