package tda;

/*
 * Implementacion del TDA Cola (FIFO) mediante lista enlazada propia,
 * sin utilizar clases de java.util.
 *
 * Mantiene referencias al frente (cabeza) y al final (ultimo) para que
 * encolar y desencolar sean O(1).
 */
public class Cola<T> implements ICola<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato      = dato;
            this.siguiente = null;
        }
    }

    private Nodo<T> frente;  // primer nodo: el proximo en salir
    private Nodo<T> ultimo;  // ultimo nodo: donde se encola
    private int     tamanio;

    public Cola() {
        this.frente  = null;
        this.ultimo  = null;
        this.tamanio = 0;
    }

    @Override
    public void encolar(T elemento) {
        if (elemento == null)
            throw new IllegalArgumentException("No se puede encolar un elemento nulo.");

        // siempre agrego al final, como cuando te ponés ultimo en una fila
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (estaVacia()) {
            frente = nuevo; // si estaba vacia, el nuevo es frente y final a la vez
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
        tamanio++;
    }

    @Override
    public T desencolar() {
        if (estaVacia())
            throw new IllegalStateException("La cola esta vacia.");

        // sale el primero que entro (el del frente)
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) ultimo = null; // si no queda nadie, reseteo el final
        tamanio--;
        return dato;
    }

    @Override
    public T frente() {
        if (estaVacia())
            throw new IllegalStateException("La cola esta vacia.");
        return frente.dato;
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
        Nodo<T> actual = frente;
        while (actual != null) {
            resultado = resultado + actual.dato;
            if (actual.siguiente != null) resultado = resultado + ", ";
            actual = actual.siguiente;
        }
        resultado = resultado + "]";
        return resultado;
    }
}
