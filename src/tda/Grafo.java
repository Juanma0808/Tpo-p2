package tda;

/*
 * Implementacion del TDA Grafo no dirigido, construida encadenando
 * otros TDA propios (sin clases de java.util):
 *
 *   - adyacencia: Diccionario<T, Lista<T>>
 *        Asocia cada vertice con la lista de sus vecinos directos.
 *   - El recorrido BFS de gradoSeparacion usa Cola<T> (frontera)
 *        y Diccionario<T, Integer> (distancias / visitados).
 */
public class Grafo<T> implements IGrafo<T> {

    // Cada vertice se asocia a la lista de sus vecinos directos
    private Diccionario<T, Lista<T>> adyacencia;

    public Grafo() {
        this.adyacencia = new Diccionario<>();
    }

    @Override
    public void agregarVertice(T vertice) {
        if (vertice == null)
            throw new IllegalArgumentException("El vertice no puede ser nulo.");
        if (!adyacencia.contiene(vertice)) {
            adyacencia.insertar(vertice, new Lista<>());
        }
    }

    @Override
    public boolean existeVertice(T vertice) {
        return adyacencia.contiene(vertice);
    }

    @Override
    public void conectar(T v1, T v2) {
        if (!existeVertice(v1))
            throw new IllegalArgumentException("Vertice no existe: " + v1);
        if (!existeVertice(v2))
            throw new IllegalArgumentException("Vertice no existe: " + v2);
        if (estanConectados(v1, v2))
            throw new IllegalStateException("Los vertices " + v1 + " y " + v2 + " ya estan conectados.");

        // como es no dirigido, la conexion va en los dos sentidos:
        // me agrego en la lista del otro y el otro en la mia
        adyacencia.obtener(v1).agregar(v2);
        adyacencia.obtener(v2).agregar(v1);
    }

    @Override
    public boolean estanConectados(T v1, T v2) {
        Lista<T> vecinos = adyacencia.obtener(v1);
        if (vecinos == null) return false;
        return vecinos.contiene(v2);
    }

    @Override
    public void eliminarVertice(T vertice) {
        if (!existeVertice(vertice)) return;

        // Quitamos el vertice del diccionario de adyacencias
        adyacencia.eliminar(vertice);

        // Quitamos las referencias a ese vertice en las listas del resto
        Lista<T> claves = adyacencia.claves();
        for (int i = 0; i < claves.longitud(); i++) {
            Lista<T> vecinos = adyacencia.obtener(claves.obtener(i));
            for (int j = 0; j < vecinos.longitud(); j++) {
                if (vecinos.obtener(j).equals(vertice)) {
                    vecinos.eliminarEn(j);
                    break;
                }
            }
        }
    }

    @Override
    public Lista<T> adyacentes(T vertice) {
        Lista<T> vecinos = adyacencia.obtener(vertice);
        if (vecinos == null) return new Lista<>();
        return vecinos;
    }

    @Override
    public int cantidadVertices() {
        return adyacencia.longitud();
    }

    @Override
    public int gradoSeparacion(T origen, T destino) {
        if (!existeVertice(origen) || !existeVertice(destino)) return -1;
        if (origen.equals(destino)) return 0;

        // BFS: arranco en el origen y voy avanzando de a un nivel a la vez.
        // la cola me da a quien visitar y el diccionario guarda a que distancia
        // esta cada uno (y de paso me sirve para no repetir).
        Cola<T> frontera = new Cola<>();
        Diccionario<T, Integer> distancia = new Diccionario<>();

        frontera.encolar(origen);
        distancia.insertar(origen, 0);

        while (!frontera.estaVacia()) {
            T actual = frontera.desencolar();
            int distActual = distancia.obtener(actual);

            Lista<T> vecinos = adyacentes(actual);
            for (int i = 0; i < vecinos.longitud(); i++) {
                T vecino = vecinos.obtener(i);
                if (vecino.equals(destino)) return distActual + 1; // lo encontre

                // si no lo vi antes, le anoto la distancia y lo dejo para visitar
                if (!distancia.contiene(vecino)) {
                    distancia.insertar(vecino, distActual + 1);
                    frontera.encolar(vecino);
                }
            }
        }
        return -1; // no hay camino entre los dos
    }
}
