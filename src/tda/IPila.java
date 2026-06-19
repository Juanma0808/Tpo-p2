package tda;

/*
 * Contrato del TDA Pila (LIFO: el ultimo en entrar es el primero en salir).
 */
public interface IPila<T> {

    // Apila un elemento en el tope de la pila.
    void apilar(T elemento);

    // Desapila y retorna el elemento del tope.
    T desapilar();

    // Retorna el elemento del tope sin desapilarlo.
    T tope();

    // Cantidad de elementos en la pila.
    int longitud();

    // Indica si la pila no tiene elementos.
    boolean estaVacia();
}
