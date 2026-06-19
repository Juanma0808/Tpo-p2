package interfaces;

import entidades.Usuario;
import tda.Lista;

/*
 * Contrato que define las operaciones de la red profesional.
 * Usa Lista propio en lugar de java.util.List.
 */
public interface IGestorRed {

    void registrarUsuario(Usuario u);

    Usuario buscarUsuario(String id);

    void eliminarUsuario(String id);

    void conectar(String id1, String id2);

    int gradoSeparacion(String id1, String id2);

    /*
     * Recomienda contactos de segundo grado.
     * Retorna Lista<String> (TDA propio) en lugar de java.util.List.
     */
    Lista<String> recomendar(String id);
}
