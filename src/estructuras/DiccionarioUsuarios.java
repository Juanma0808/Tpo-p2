package estructuras;

import entidades.Usuario;
import java.util.HashMap;

/**
 * Estructura que envuelve un HashMap para permitir la recuperación
 * inmediata de perfiles de usuario mediante su identificador único.
 *
 * Complejidad de búsqueda: O(1) promedio (hash).
 * Previene IDs duplicados en el registro.
 */
public class DiccionarioUsuarios {

    // Tabla hash interna: clave = ID del usuario, valor = objeto Usuario
    private HashMap<String, Usuario> tabla;

    /**
     * Constructor: inicializa el diccionario vacío.
     */
    public DiccionarioUsuarios() {
        this.tabla = new HashMap<>();
    }

    /**
     * Agrega un nuevo usuario al diccionario.
     * Valida que el usuario no sea null y que su ID no esté duplicado.
     *
     * @param usuario El usuario a registrar.
     * @throws IllegalArgumentException si el usuario es null.
     * @throws IllegalStateException    si ya existe un usuario con ese ID.
     */
    public void agregar(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("No se puede agregar un usuario nulo al diccionario.");
        }
        if (contiene(usuario.getId())) {
            throw new IllegalStateException(
                "Ya existe un usuario con el ID '" + usuario.getId() + "'. IDs duplicados no permitidos."
            );
        }
        tabla.put(usuario.getId(), usuario);
        System.out.println("[Diccionario] Usuario '" + usuario.getId() + "' registrado correctamente.");
    }

    /**
     * Busca y retorna un usuario por su ID único.
     *
     * @param id El identificador a buscar. No puede ser null ni vacío.
     * @return El Usuario correspondiente, o null si no existe.
     * @throws IllegalArgumentException si el ID es null o vacío.
     */
    public Usuario buscar(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de búsqueda no puede ser nulo o vacío.");
        }
        return tabla.get(id.trim());
    }

    /**
     * Elimina un usuario del diccionario por su ID.
     *
     * @param id El identificador del usuario a eliminar.
     * @throws IllegalArgumentException si el ID es null o vacío.
     * @throws IllegalStateException    si no existe un usuario con ese ID.
     */
    public void eliminar(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID para eliminar no puede ser nulo o vacío.");
        }
        if (!contiene(id.trim())) {
            throw new IllegalStateException("No existe un usuario con el ID '" + id + "'.");
        }
        tabla.remove(id.trim());
        System.out.println("[Diccionario] Usuario '" + id + "' eliminado correctamente.");
    }

    /**
     * Verifica si existe un usuario con el ID indicado.
     *
     * @param id El identificador a verificar.
     * @return true si existe, false en caso contrario.
     */
    public boolean contiene(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        return tabla.containsKey(id.trim());
    }

    /**
     * Retorna la cantidad de usuarios registrados.
     */
    public int tamanio() {
        return tabla.size();
    }
}