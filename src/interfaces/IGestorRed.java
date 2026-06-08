package interfaces;

import entidades.Usuario;
import java.util.List;

/**
 * Contrato que define las operaciones de la red profesional.
 *
 * Agrupa dos responsabilidades:
 *   1. Gestion de usuarios: registrar, buscar y eliminar perfiles.
 *   2. Gestion del grafo de contactos: conectar usuarios, calcular
 *      grado de separacion y recomendar nuevos contactos.
 *
 * Al definirlas en una interfaz se garantiza que cualquier clase que
 * implemente IGestorRed exponga exactamente estas operaciones,
 * favoreciendo la modularidad y la escalabilidad del sistema.
 */
public interface IGestorRed {

    /**
     * Registra un nuevo usuario en la plataforma.
     * @param u Usuario a registrar. No puede ser null ni tener ID duplicado.
     */
    void registrarUsuario(Usuario u);

    /**
     * Busca y devuelve un usuario por su identificador unico.
     * Busqueda en O(1) gracias al HashMap interno.
     * @param id Identificador del usuario.
     * @return El Usuario encontrado, o null si no existe.
     */
    Usuario buscarUsuario(String id);

    /**
     * Elimina un usuario del sistema y todas sus conexiones del grafo.
     * @param id Identificador del usuario a eliminar.
     */
    void eliminarUsuario(String id);

    /**
     * Crea una conexion profesional bidireccional entre dos usuarios.
     * Al ser un grafo no dirigido, si A conecta con B, entonces B conecta con A.
     * @param id1 ID del primer usuario.
     * @param id2 ID del segundo usuario.
     */
    void conectar(String id1, String id2);

    /**
     * Calcula la cantidad minima de conexiones entre dos usuarios usando BFS.
     * Retorna 0 si son la misma persona, -1 si no hay camino.
     * @param id1 ID del usuario origen.
     * @param id2 ID del usuario destino.
     * @return Grado de separacion (>= 0), o -1 si no hay camino.
     */
    int gradoSeparacion(String id1, String id2);

    /**
     * Recomienda contactos de segundo grado para un usuario.
     * Son contactos de sus contactos que el usuario aun no conoce.
     * @param id ID del usuario para quien se generan recomendaciones.
     * @return Lista de IDs de usuarios recomendados.
     */
    List<String> recomendar(String id);
}
