package tda;


public class Cola<T> implements ICola<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato      = dato;
            this.siguiente = null;
        }
    }

    private Nodo<T> frente;  
    private Nodo<T> ultimo;  
    private int     tamaño;

    public Cola() {
        this.frente  = null;
        this.ultimo  = null;
        this.tamaño = 0;
    }

    @Override
    public void encolar(T elemento) {
        if (elemento == null)
            throw new IllegalArgumentException("No se puede encolar un elemento nulo.");

        Nodo<T> nuevo = new Nodo<>(elemento);
        if (estaVacia()) {
            frente = nuevo; // cola vacia: el nuevo nodo es frente y ultimo
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo; // enlazamos al final
            ultimo = nuevo;
        }
        tamaño++;
    }

    @Override
    public T desencolar() {
        if (estaVacia())
            throw new IllegalStateException("La cola esta vacia.");

        T dato = frente.dato;
        frente = frente.siguiente; // avanzamos el frente
        if (frente == null) ultimo = null; // la cola quedo vacia
        tamaño--;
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
        return tamaño;
    }

    @Override
    public boolean estaVacia() {
        return tamaño == 0;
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
