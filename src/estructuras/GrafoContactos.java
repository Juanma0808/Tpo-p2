package estructuras;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Grafo NO dirigido que representa la red de conexiones profesionales.
 * Cada nodo es el ID de un usuario; cada arista representa una relación
 * profesional bidireccional entre dos personas.
 *
 * Implementación mediante lista de adyacencia (Map de listas).
 * Permite calcular grado de separación con BFS y recomendar contactos.
 */
public class GrafoContactos {

    // Lista de adyacencia: clave = ID de usuario, valor = lista de IDs conectados
    private Map<String, List<String>> adyacencia;

    /**
     * Constructor: inicializa el grafo vacío.
     */
    public GrafoContactos() {
        this.adyacencia = new HashMap<>();
    }

    /**
     * Agrega un nuevo usuario como nodo en el grafo.
     *
     * @param usuario ID del usuario a agregar como nodo.
     */
    public void agregarUsuario(String usuario) {
        // TODO: implementar en la siguiente etapa
        throw new UnsupportedOperationException("agregarUsuario() aún no implementado.");
    }

    /**
     * Crea una conexión (arista) bidireccional entre dos usuarios.
     *
     * @param id1 ID del primer usuario.
     * @param id2 ID del segundo usuario.
     */
    public void conectar(String id1, String id2) {
        // TODO: implementar en la siguiente etapa
        throw new UnsupportedOperationException("conectar() aún no implementado.");
    }

    /**
     * Calcula el grado de separación entre dos usuarios usando BFS.
     * Retorna el número mínimo de conexiones entre id1 e id2.
     * Retorna -1 si no existe camino entre ellos.
     *
     * @param id1 ID del usuario origen.
     * @param id2 ID del usuario destino.
     * @return Grado de separación (entero >= 0), o -1 si no hay camino.
     */
    public int gradoSeparacion(String id1, String id2) {
        // TODO: implementar BFS en la siguiente etapa
        throw new UnsupportedOperationException("gradoSeparacion() aún no implementado.");
    }

    /**
     * Recomienda posibles contactos para un usuario basándose en
     * contactos de segundo grado (amigos de amigos no conectados aún).
     *
     * @param id ID del usuario para quien se generan recomendaciones.
     * @return Lista de IDs de usuarios recomendados.
     */
    public List<String> recomendarContactos(String id) {
        // TODO: implementar en la siguiente etapa
        throw new UnsupportedOperationException("recomendarContactos() aún no implementado.");
    }

    public Map<String, List<String>> getAdyacencia() { return adyacencia; }
}