package tda;

/*
 * Contrato del TDA Diccionario (mapa de pares clave-valor).
 * Asocia una clave unica K con un valor V.
 */
public interface IDiccionario<K, V> {

    // Inserta o actualiza el valor asociado a una clave.
    void insertar(K clave, V valor);

    // Retorna el valor asociado a la clave, o null si no existe.
    V obtener(K clave);

    // Elimina la entrada de una clave. Retorna true si existia.
    boolean eliminar(K clave);

    // Indica si el diccionario contiene la clave dada.
    boolean contiene(K clave);

    // Retorna una lista con todas las claves almacenadas.
    Lista<K> claves();

    // Cantidad de entradas en el diccionario.
    int longitud();

    // Indica si el diccionario no tiene entradas.
    boolean estaVacio();
}
