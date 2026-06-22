package interfaces;

import model.Usuario;
import tda.Lista;

//Define todas las operaciones de la red profesional.

public interface IGestorRed {
	
	//Doy de alta un usuario: lo guardo en el diccionario (para buscarlo por id) y lo sumo al grafo como nodo (para despues poder conectarlo).
    void registrarUsuario(Usuario u);
    //Busca un usuario por ID en el diccionario. Retorna null si no existe.
    Usuario buscarUsuario(String id);
    //Elimina un usuario del diccionario y del grafo (con sus aristas)
    void eliminarUsuario(String id);
    //Conecta dos usuarios de forma bidireccional.
    void conectar(String id1, String id2);
    //Calcula el grado de separacion entre dos usuarios.
    int gradoSeparacion(String id1, String id2);
    //Recomienda contactos de segundo grado (amigos de mis amigos).
    Lista<String> recomendar(String id);
}
