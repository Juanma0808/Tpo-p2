import entidades.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Controlador principal de la red profesional.
 * Integra internamente:
 *   - Diccionario de usuarios (arreglo de pares clave-valor)
 *   - Grafo de contactos (listas de adyacencia con arreglos)
 */
public class RedProfesional {

    // =====================================================================
    // DICCIONARIO DE USUARIOS (arreglo de entradas clave-valor)
    // =====================================================================

    private static class EntradaUsuario {
        String id;
        Usuario usuario;
        EntradaUsuario(String id, Usuario usuario) { this.id = id; this.usuario = usuario; }
    }

    private EntradaUsuario[] entradas;
    private int cantUsuarios;
    private static final int CAPACIDAD_INICIAL = 10;

    // =====================================================================
    // GRAFO DE CONTACTOS (lista de adyacencia: arreglo de nodos con vecinos)
    // =====================================================================

    private static class NodoGrafo {
        String id;
        String[] vecinos;   // IDs de contactos directos
        int cantVecinos;
        NodoGrafo(String id) {
            this.id = id;
            this.vecinos = new String[CAPACIDAD_INICIAL];
            this.cantVecinos = 0;
        }
        void agregarVecino(String vecinoId) {
            // Evitar duplicados
            for (int i = 0; i < cantVecinos; i++) if (vecinos[i].equals(vecinoId)) return;
            if (cantVecinos == vecinos.length) {
                // Crecer el arreglo de vecinos
                String[] nuevo = new String[vecinos.length * 2];
                for (int i = 0; i < cantVecinos; i++) nuevo[i] = vecinos[i];
                vecinos = nuevo;
            }
            vecinos[cantVecinos++] = vecinoId;
        }
    }

    private NodoGrafo[] nodos;
    private int cantNodos;

    // =====================================================================
    // CONSTRUCTOR
    // =====================================================================

    public RedProfesional() {
        this.entradas    = new EntradaUsuario[CAPACIDAD_INICIAL];
        this.cantUsuarios = 0;
        this.nodos       = new NodoGrafo[CAPACIDAD_INICIAL];
        this.cantNodos   = 0;
    }

    // =====================================================================
    // OPERACIONES DE USUARIOS
    // =====================================================================

    /** Registra un usuario en el diccionario y en el grafo. */
    public void registrarUsuario(Usuario u) {
        if (u == null) throw new IllegalArgumentException("El usuario no puede ser nulo.");
        if (buscarUsuario(u.getId()) != null)
            throw new IllegalStateException("Ya existe un usuario con id: " + u.getId());
        if (cantUsuarios == entradas.length) crecerEntradas();
        entradas[cantUsuarios++] = new EntradaUsuario(u.getId(), u);
        agregarNodoGrafo(u.getId());
        u.registrar();
    }

    /** Busca un usuario por ID. Retorna null si no existe. */
    public Usuario buscarUsuario(String id) {
        for (int i = 0; i < cantUsuarios; i++)
            if (entradas[i].id.equals(id)) return entradas[i].usuario;
        return null;
    }

    private void crecerEntradas() {
        EntradaUsuario[] nuevo = new EntradaUsuario[entradas.length * 2];
        for (int i = 0; i < cantUsuarios; i++) nuevo[i] = entradas[i];
        entradas = nuevo;
    }

    // =====================================================================
    // OPERACIONES DEL GRAFO
    // =====================================================================

    /** Agrega un nodo al grafo si no existe. */
    private void agregarNodoGrafo(String id) {
        if (buscarNodo(id) != null) return;
        if (cantNodos == nodos.length) {
            NodoGrafo[] nuevo = new NodoGrafo[nodos.length * 2];
            for (int i = 0; i < cantNodos; i++) nuevo[i] = nodos[i];
            nodos = nuevo;
        }
        nodos[cantNodos++] = new NodoGrafo(id);
    }

    private NodoGrafo buscarNodo(String id) {
        for (int i = 0; i < cantNodos; i++)
            if (nodos[i].id.equals(id)) return nodos[i];
        return null;
    }

    /** Conecta dos usuarios de forma bidireccional. Lanza excepción si ya están conectados. */
    public void conectar(String id1, String id2) {
        if (buscarUsuario(id1) == null) throw new IllegalArgumentException("Usuario no registrado: " + id1);
        if (buscarUsuario(id2) == null) throw new IllegalArgumentException("Usuario no registrado: " + id2);
        // Verificar si ya están conectados
        NodoGrafo nodo1 = buscarNodo(id1);
        for (int i = 0; i < nodo1.cantVecinos; i++) {
            if (nodo1.vecinos[i].equals(id2))
                throw new IllegalStateException("Los usuarios " + id1 + " y " + id2 + " ya están conectados.");
        }
        buscarNodo(id1).agregarVecino(id2);
        buscarNodo(id2).agregarVecino(id1);
        System.out.println("[Red] Conectados: " + id1 + " ↔ " + id2);
    }

    /**
     * Calcula el grado de separación entre dos usuarios usando BFS.
     * Retorna -1 si no hay camino.
     */
    public int gradoSeparacion(String id1, String id2) {
        if (id1.equals(id2)) return 0;

        // BFS con cola manual (arreglo circular simple)
        String[] cola      = new String[cantNodos];
        int[]    distancia = new int[cantNodos];
        String[] visitados = new String[cantNodos];
        int frente = 0, fin = 0, cantVisitados = 0;

        cola[fin++] = id1;
        visitados[cantVisitados++] = id1;
        distancia[0] = 0;

        while (frente < fin) {
            String actual = cola[frente];
            int dist = distancia[frente++];

            NodoGrafo nodo = buscarNodo(actual);
            if (nodo == null) continue;

            for (int i = 0; i < nodo.cantVecinos; i++) {
                String vecino = nodo.vecinos[i];
                if (vecino.equals(id2)) return dist + 1;
                // Verificar si ya fue visitado
                boolean yaVisitado = false;
                for (int j = 0; j < cantVisitados; j++) if (visitados[j].equals(vecino)) { yaVisitado = true; break; }
                if (!yaVisitado) {
                    visitados[cantVisitados++] = vecino;
                    cola[fin] = vecino;
                    distancia[fin++] = dist + 1;
                }
            }
        }
        return -1;
    }

    /**
     * Elimina un usuario del diccionario y lo desconecta del grafo.
     */
    public void eliminarUsuario(String id) {
        // Eliminar del diccionario
        boolean eliminado = false;
        for (int i = 0; i < cantUsuarios; i++) {
            if (entradas[i].id.equals(id)) {
                entradas[i] = entradas[--cantUsuarios];
                entradas[cantUsuarios] = null;
                eliminado = true;
                break;
            }
        }
        if (!eliminado) { System.out.println("[Red] Usuario " + id + " no encontrado."); return; }

        // Eliminar el nodo del grafo
        for (int i = 0; i < cantNodos; i++) {
            if (nodos[i].id.equals(id)) {
                nodos[i] = nodos[--cantNodos];
                nodos[cantNodos] = null;
                break;
            }
        }
        // Eliminar las referencias a ese id en los vecinos de otros nodos
        for (int i = 0; i < cantNodos; i++) {
            NodoGrafo n = nodos[i];
            for (int j = 0; j < n.cantVecinos; j++) {
                if (n.vecinos[j].equals(id)) {
                    n.vecinos[j] = n.vecinos[--n.cantVecinos];
                    n.vecinos[n.cantVecinos] = null;
                    break;
                }
            }
        }
        System.out.println("[Red] Usuario " + id + " eliminado del sistema.");
    }

    /**
     * Retorna el grafo como Map<String, List<String>> para visualización.
     * Clave: id de usuario, Valor: lista de ids de sus contactos.
     */
    public Map<String, List<String>> getGrafo() {
        Map<String, List<String>> mapa = new HashMap<>();
        for (int i = 0; i < cantNodos; i++) {
            List<String> vecinos = new ArrayList<>();
            for (int j = 0; j < nodos[i].cantVecinos; j++) vecinos.add(nodos[i].vecinos[j]);
            mapa.put(nodos[i].id, vecinos);
        }
        return mapa;
    }

    /**
     * Recomienda contactos de segundo grado (amigos de amigos que aún
     * no son contactos directos del usuario).
     */
    public List<String> recomendar(String id) {
        NodoGrafo nodo = buscarNodo(id);
        if (nodo == null) return new ArrayList<>();

        List<String> recomendados = new ArrayList<>();
        for (int i = 0; i < nodo.cantVecinos; i++) {
            NodoGrafo contacto = buscarNodo(nodo.vecinos[i]);
            if (contacto == null) continue;
            for (int j = 0; j < contacto.cantVecinos; j++) {
                String candidato = contacto.vecinos[j];
                if (candidato.equals(id)) continue;
                // Verificar que no sea ya contacto directo ni esté ya en la lista
                boolean esDirecto = false;
                for (int k = 0; k < nodo.cantVecinos; k++) if (nodo.vecinos[k].equals(candidato)) { esDirecto = true; break; }
                if (!esDirecto && !recomendados.contains(candidato)) recomendados.add(candidato);
            }
        }
        return recomendados;
    }
}
