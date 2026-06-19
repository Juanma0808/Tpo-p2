import entidades.Usuario;
import interfaces.IGestorRed;
import tda.ILista;
import tda.Lista;

/*
 * Controlador principal de la red profesional.
 * Implementa IGestorRed sin importar ninguna clase de java.util.
 *
 * Estructuras propias utilizadas:
 *
 *   DICCIONARIO de usuarios (arreglo manual de pares clave-valor):
 *     EntradaUsuario[] entradas — crece dinamicamente al duplicarse.
 *     Busqueda lineal O(n): recorre el arreglo comparando IDs.
 *
 *   GRAFO NO DIRIGIDO (arreglo de NodoGrafo, cada uno con arreglo de vecinos):
 *     NodoGrafo[] nodos — cada nodo tiene String[] vecinos dinamico.
 *     Aristas bidireccionales: conectar(A,B) agrega B en vecinos de A
 *     y A en vecinos de B.
 *
 *   TDA Lista propio (Lista<T>) para retornar colecciones sin java.util.
 */
public class RedProfesional implements IGestorRed {

    // =========================================================
    // DICCIONARIO DE USUARIOS
    // =========================================================

    /*
     * Par clave-valor del diccionario: ID → Usuario.
     */
    private static class EntradaUsuario {
        String  id;
        Usuario usuario;
        EntradaUsuario(String id, Usuario usuario) {
            this.id      = id;
            this.usuario = usuario;
        }
    }

    // Arreglo dinamico de entradas (se duplica al llenarse)
    private EntradaUsuario[] entradas;
    private int              cantUsuarios;
    private static final int CAPACIDAD_INICIAL = 10;

    // =========================================================
    // GRAFO NO DIRIGIDO — Lista de adyacencia con arreglos
    // =========================================================

    /*
     * Nodo del grafo: almacena el ID del usuario y un arreglo dinamico
     * de IDs vecinos (contactos directos).
     */
    private static class NodoGrafo {
        String   id;
        String[] vecinos;
        int      cantVecinos;

        NodoGrafo(String id) {
            this.id          = id;
            this.vecinos     = new String[CAPACIDAD_INICIAL];
            this.cantVecinos = 0;
        }

        /*
         * Agrega un vecino al arreglo. Si esta lleno, duplica la capacidad.
         * Ignora duplicados silenciosamente.
         */
        void agregarVecino(String vecinoId) {
            for (int i = 0; i < cantVecinos; i++)
                if (vecinos[i].equals(vecinoId)) return; // ya existe
            if (cantVecinos == vecinos.length) {
                String[] nuevo = new String[vecinos.length * 2];
                for (int i = 0; i < cantVecinos; i++) nuevo[i] = vecinos[i];
                vecinos = nuevo;
            }
            vecinos[cantVecinos++] = vecinoId;
        }
    }

    // Arreglo dinamico de nodos del grafo
    private NodoGrafo[] nodos;
    private int         cantNodos;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public RedProfesional() {
        this.entradas     = new EntradaUsuario[CAPACIDAD_INICIAL];
        this.cantUsuarios = 0;
        this.nodos        = new NodoGrafo[CAPACIDAD_INICIAL];
        this.cantNodos    = 0;
    }

    // =========================================================
    // GESTION DE USUARIOS
    // =========================================================

    /*
     * Registra un usuario en el diccionario y lo agrega al grafo como nodo.
     */
    @Override
    public void registrarUsuario(Usuario u) {
        if (u == null) throw new IllegalArgumentException("El usuario no puede ser nulo.");
        if (buscarUsuario(u.getId()) != null)
            throw new IllegalStateException("Ya existe un usuario con id: " + u.getId());
        if (cantUsuarios == entradas.length) crecerEntradas();
        entradas[cantUsuarios++] = new EntradaUsuario(u.getId(), u);
        agregarNodoGrafo(u.getId());
        u.registrar();
    }

    /*
     * Busca un usuario por ID recorriendo el arreglo. O(n).
     * Retorna null si no existe.
     */
    @Override
    public Usuario buscarUsuario(String id) {
        for (int i = 0; i < cantUsuarios; i++)
            if (entradas[i].id.equals(id)) return entradas[i].usuario;
        return null;
    }

    /*
     * Elimina un usuario del diccionario y del grafo (con sus aristas).
     */
    @Override
    public void eliminarUsuario(String id) {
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

        // Eliminamos el nodo del grafo
        for (int i = 0; i < cantNodos; i++) {
            if (nodos[i].id.equals(id)) {
                nodos[i] = nodos[--cantNodos];
                nodos[cantNodos] = null;
                break;
            }
        }
        // Eliminamos la referencia a ese id en los vecinos del resto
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

    // Duplica el arreglo de entradas cuando se llena
    private void crecerEntradas() {
        EntradaUsuario[] nuevo = new EntradaUsuario[entradas.length * 2];
        for (int i = 0; i < cantUsuarios; i++) nuevo[i] = entradas[i];
        entradas = nuevo;
    }

    // =========================================================
    // GESTION DEL GRAFO
    // =========================================================

    /*
     * Agrega un nodo al grafo si no existe ya.
     */
    private void agregarNodoGrafo(String id) {
        if (buscarNodo(id) != null) return;
        if (cantNodos == nodos.length) {
            NodoGrafo[] nuevo = new NodoGrafo[nodos.length * 2];
            for (int i = 0; i < cantNodos; i++) nuevo[i] = nodos[i];
            nodos = nuevo;
        }
        nodos[cantNodos++] = new NodoGrafo(id);
    }

    // Busca un NodoGrafo por ID. Retorna null si no existe.
    private NodoGrafo buscarNodo(String id) {
        for (int i = 0; i < cantNodos; i++)
            if (nodos[i].id.equals(id)) return nodos[i];
        return null;
    }

    /*
     * Conecta dos usuarios de forma bidireccional.
     * Lanza excepcion si alguno no existe o ya estan conectados.
     */
    @Override
    public void conectar(String id1, String id2) {
        if (buscarUsuario(id1) == null)
            throw new IllegalArgumentException("Usuario no registrado: " + id1);
        if (buscarUsuario(id2) == null)
            throw new IllegalArgumentException("Usuario no registrado: " + id2);
        NodoGrafo nodo1 = buscarNodo(id1);
        for (int i = 0; i < nodo1.cantVecinos; i++) {
            if (nodo1.vecinos[i].equals(id2))
                throw new IllegalStateException("Los usuarios " + id1 + " y " + id2 + " ya estan conectados.");
        }
        buscarNodo(id1).agregarVecino(id2);
        buscarNodo(id2).agregarVecino(id1);
        System.out.println("[Red] Conectados: " + id1 + " <-> " + id2);
    }

    /*
     * Calcula el grado de separacion entre dos usuarios usando BFS.
     *
     * BFS con arreglos propios (sin Queue ni Map de java.util):
     *   - cola[]      : arreglo circular de IDs pendientes de visitar.
     *   - distancia[] : distancia desde id1 para cada posicion de cola.
     *   - visitados[] : IDs ya procesados para evitar ciclos.
     *
     * Retorna -1 si no existe camino entre id1 e id2.
     */
    @Override
    public int gradoSeparacion(String id1, String id2) {
        if (id1.equals(id2)) return 0;

        String[] cola       = new String[cantNodos];
        int[]    distancia  = new int[cantNodos];
        String[] visitados  = new String[cantNodos];
        int frente = 0, fin = 0, cantVisitados = 0;

        cola[fin]      = id1;
        distancia[fin] = 0;
        fin++;
        visitados[cantVisitados++] = id1;

        while (frente < fin) {
            String actual    = cola[frente];
            int    distActual = distancia[frente];
            frente++;

            NodoGrafo nodo = buscarNodo(actual);
            if (nodo == null) continue;

            for (int i = 0; i < nodo.cantVecinos; i++) {
                String vecino = nodo.vecinos[i];
                if (vecino.equals(id2)) return distActual + 1;

                // Verificamos si ya fue visitado
                boolean yaVisitado = false;
                for (int j = 0; j < cantVisitados; j++) {
                    if (visitados[j].equals(vecino)) { yaVisitado = true; break; }
                }
                if (!yaVisitado) {
                    visitados[cantVisitados++] = vecino;
                    cola[fin]      = vecino;
                    distancia[fin] = distActual + 1;
                    fin++;
                }
            }
        }
        return -1; // sin camino
    }

    /*
     * Recomienda contactos de segundo grado (amigos de amigos no directos).
     * Retorna ILista<String> propio, sin java.util.List.
     */
    @Override
    public ILista<String> recomendar(String id) {
        ILista<String> recomendados = new Lista<>();
        NodoGrafo nodo = buscarNodo(id);
        if (nodo == null) return recomendados;

        for (int i = 0; i < nodo.cantVecinos; i++) {
            NodoGrafo contacto = buscarNodo(nodo.vecinos[i]);
            if (contacto == null) continue;
            for (int j = 0; j < contacto.cantVecinos; j++) {
                String candidato = contacto.vecinos[j];
                if (candidato.equals(id)) continue;

                // Verificamos que no sea contacto directo
                boolean esDirecto = false;
                for (int k = 0; k < nodo.cantVecinos; k++) {
                    if (nodo.vecinos[k].equals(candidato)) { esDirecto = true; break; }
                }
                if (!esDirecto && !recomendados.contiene(candidato)) {
                    recomendados.agregar(candidato);
                }
            }
        }
        return recomendados;
    }

    /*
     * Retorna los vecinos directos de un usuario como ILista<String>.
     * Reemplaza al anterior getGrafo() que usaba Map/List de java.util.
     */
    public ILista<String> getVecinos(String id) {
        ILista<String> vecinos = new Lista<>();
        NodoGrafo nodo = buscarNodo(id);
        if (nodo == null) return vecinos;
        for (int i = 0; i < nodo.cantVecinos; i++) {
            vecinos.agregar(nodo.vecinos[i]);
        }
        return vecinos;
    }
}
