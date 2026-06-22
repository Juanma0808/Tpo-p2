package tda;

/*
 * Implementacion del TDA Pila (LIFO) mediante lista enlazada,
 *
 * El tope de la pila es siempre la cabeza de la lista, por lo que
 * apilar y desapilar son O(1).
 */
public class Pila<T> implements IPila<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato      = dato;
            this.siguiente = null;
        }
    }

    private Nodo<T> tope;     // primer nodo: el proximo en salir
    private int     tamanio;

    public Pila() {
        this.tope    = null;
        this.tamanio = 0;
    }

    @Override
    public void apilar(T elemento) {
        if (elemento == null)
            throw new IllegalArgumentException("No se puede apilar un elemento nulo.");

        // el que entra queda arriba de todo, asi que pasa a ser el nuevo tope
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamanio++;
    }

    @Override
    public T desapilar() {
        if (estaVacia())
            throw new IllegalStateException("La pila esta vacia.");

        // saco el de arriba y el tope baja al que seguia
        T dato = tope.dato;
        tope = tope.siguiente;
        tamanio--;
        return dato;
    }

    @Override
    public T tope() {
        if (estaVacia())
            throw new IllegalStateException("La pila esta vacia.");
        return tope.dato;
    }

    @Override
    public int longitud() {
        return tamanio;
    }

    @Override
    public boolean estaVacia() {
        return tamanio == 0;
    }

    @Override
    public String toString() {
        String resultado = "[";
        Nodo<T> actual = tope;
        while (actual != null) {
            resultado = resultado + actual.dato;
            if (actual.siguiente != null) resultado = resultado + ", ";
            actual = actual.siguiente;
        }
        resultado = resultado + "]";
        return resultado;
    }
}
