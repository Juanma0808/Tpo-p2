package tda;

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
    private int     tamaño;

    public Pila() {
        this.tope    = null;
        this.tamaño = 0;
    }

    @Override
    public void apilar(T elemento) {
        if (elemento == null)
            throw new IllegalArgumentException("No se puede apilar un elemento nulo.");

        // El que entra queda arriba de todo, asi que pasa a ser el nuevo tope
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamaño++;
    }

    @Override
    public T desapilar() {
        if (estaVacia())
            throw new IllegalStateException("La pila esta vacia.");

        // Saco el de arriba y el tope baja al que seguia
        T dato = tope.dato;
        tope = tope.siguiente;
        tamaño--;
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
        return tamaño;
    }

    @Override
    public boolean estaVacia() {
        return tamaño == 0;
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
