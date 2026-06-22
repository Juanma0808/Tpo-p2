package controller;

import model.Usuario;
import interfaces.IGestorRed;
import tda.Diccionario;
import tda.Grafo;
import tda.Lista;

/*
 * Controlador principal de la red profesional
 *
 *   DICCIONARIO de usuarios: Diccionario<String, Usuario>
 *     Asocia el ID de cada usuario con su objeto Usuario.
 *
 *   GRAFO de contactos: Grafo<String>
 *     Vertices = IDs de usuarios; aristas = conexiones profesionales.
 *     El propio TDA Grafo resuelve el grado de separacion con BFS.
 */

public class RedProfesional implements IGestorRed {

    private Diccionario<String, Usuario> usuarios;
    private Grafo<String> contactos;

    public RedProfesional() {
        this.usuarios  = new Diccionario<>();
        this.contactos = new Grafo<>();
    }

    @Override
    public void registrarUsuario(Usuario u) {
        if (u == null) throw new IllegalArgumentException("El usuario no puede ser nulo.");
        if (usuarios.contiene(u.getId()))
            throw new IllegalStateException("Ya existe un usuario con id: " + u.getId());
        usuarios.insertar(u.getId(), u);
        contactos.agregarVertice(u.getId());
        u.registrar();
    }

    @Override
    public Usuario buscarUsuario(String id) {
        return usuarios.obtener(id);
    }

    @Override
    public void eliminarUsuario(String id) {
        if (!usuarios.contiene(id)) {
            System.out.println("[Red] Usuario " + id + " no encontrado.");
            return;
        }
        usuarios.eliminar(id);
        contactos.eliminarVertice(id);
        System.out.println("[Red] Usuario " + id + " eliminado del sistema.");
    }

    @Override
    public void conectar(String id1, String id2) {
        if (!usuarios.contiene(id1))
            throw new IllegalArgumentException("Usuario no registrado: " + id1);
        if (!usuarios.contiene(id2))
            throw new IllegalArgumentException("Usuario no registrado: " + id2);
        contactos.conectar(id1, id2); // el TDA Grafo ya valida duplicados
        System.out.println("[Red] Conectados: " + id1 + " <-> " + id2);
    }

    @Override
    public int gradoSeparacion(String id1, String id2) {
        return contactos.gradoSeparacion(id1, id2);
    }

    @Override
    public Lista<String> recomendar(String id) {
        Lista<String> recomendados = new Lista<>();
        if (!contactos.existeVertice(id)) return recomendados;

        Lista<String> directos = contactos.adyacentes(id);
        for (int i = 0; i < directos.longitud(); i++) {
            Lista<String> segundoGrado = contactos.adyacentes(directos.obtener(i));
            for (int j = 0; j < segundoGrado.longitud(); j++) {
                String candidato = segundoGrado.obtener(j);
                // dejo afuera a mi mismo, a los que ya son mis contactos y a los repetidos
                if (!candidato.equals(id)
                        && !directos.contiene(candidato)
                        && !recomendados.contiene(candidato)) {
                    recomendados.agregar(candidato);
                }
            }
        }
        return recomendados;
    }

    //Retorna los vecinos directos de un usuario como Lista<String>. 
    public Lista<String> getVecinos(String id) {
        return contactos.adyacentes(id);
    }
}
