package tda;

/*
 * Contrato del TDA Cola (FIFO: el primero en entrar es el primero en salir).
 */
public interface ICola<T> {

    // Encola un elemento al final de la cola.
    void encolar(T elemento);

    // Desencola y retorna el elemento del frente de la cola.
    T desencolar();

    // Retorna el elemento del frente sin desencolarlo.
    T frente();

    // Cantidad de elementos en la cola.
    int longitud();

    // Indica si la cola no tiene elementos.
    boolean estaVacia();
}
