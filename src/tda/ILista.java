package tda;


public interface ILista<T> {

	//Agregamos un elemento al final de la lista
    void agregar(T elemento);
    //Busca un elemento a través de su indice en la lista
    T obtener(int indice);
    //Elimina un elemento a través de su indice en la lista
    void eliminarEn(int indice);
    //Verifica si un elemento existe en la lista
    boolean contiene(T elemento);
    //Devuelve el tamaño de la lista
    int longitud();
    //Verifica si la lista tiene elementos
    boolean estaVacia();
}
