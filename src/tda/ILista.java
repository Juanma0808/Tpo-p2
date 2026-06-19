package tda;


public interface ILista<T> {

    
    void agregar(T elemento);
    T obtener(int indice);
    void eliminarEn(int indice);
    boolean contiene(T elemento);
    int longitud();
    boolean estaVacia();
}
