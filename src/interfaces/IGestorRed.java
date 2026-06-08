package interfaces;

import entidades.Usuario;
import java.util.List;

/*
 * Contrato que define las operaciones de la red profesional.
 */
public interface IGestorRed {

    /*
     * Registra un nuevo usuario en la plataforma.
     */
    void registrarUsuario(Usuario u);

    /*
     * Busca y devuelve un usuario por su identificador unico.
     */
    Usuario buscarUsuario(String id);

    /*
     * Elimina un usuario del sistema y todas sus conexiones del grafo.
     */
    void eliminarUsuario(String id);

    /*
     * Crea una conexion profesional bidireccional entre dos usuarios.
     */
    void conectar(String id1, String id2);

    /*
     * Calcula la cantidad minima de conexiones entre dos usuarios usando BFS.
     */
    int gradoSeparacion(String id1, String id2);

    /*
     * Recomienda contactos de segundo grado para un usuario.
     */
    List<String> recomendar(String id);
}
