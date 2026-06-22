package tda;

public class Lista<T> implements ILista<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato      = dato;
            this.siguiente = null;
        }
    }
    private Nodo<T> cabeza;
    private int tamaño;
    
    
    public Lista() {
        this.cabeza  = null;
        this.tamaño = 0;
    }

    @Override
    public void agregar(T elemento) {
        if (elemento == null)
            throw new IllegalArgumentException("No se puede agregar un elemento nulo a la lista.");

        Nodo<T> nuevo = new Nodo<>(elemento);

        if (cabeza == null) {
            cabeza = nuevo; // lista vacia: el nuevo nodo es la cabeza
        } else {
            // Recorremos hasta el ultimo nodo
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo; // enlazamos al final
        }
        tamaño++;
    }

    @Override
    public T obtener(int indice) {
        validarIndice(indice);
        Nodo<T> actual = cabeza;
        //Recorremos lista desde inicio hasta el indice dado
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    @Override
    public void eliminarEn(int indice) {
        validarIndice(indice);

        if (indice == 0) {
            cabeza = cabeza.siguiente; // eliminamos la cabeza
        } else {
            // Llegamos al nodo ANTERIOR al que queremos eliminar
            Nodo<T> anterior = cabeza;
            for (int i = 0; i < indice - 1; i++) {
                anterior = anterior.siguiente;
            }
            // Saltamos el nodo a eliminar enlazando con el siguiente
            anterior.siguiente = anterior.siguiente.siguiente;
        }
        tamaño--;
    }

    @Override
    public boolean contiene(T elemento) {
        Nodo<T> actual = cabeza;
        //Recorremos hasta encontrar elemento o finalizar la lista
        while (actual != null) {
            if (actual.dato.equals(elemento)) return true;
            actual = actual.siguiente;
        }
        return false;
    }


    @Override
    public int longitud() {
        return tamaño;
    }


    @Override
    public boolean estaVacia() {
        return tamaño == 0;
    }

    // Funcion auxiliar para validar que se pase un indice válido
    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamaño)
            throw new IndexOutOfBoundsException(
                "Indice " + indice + " fuera de rango. Tamanio actual: " + tamaño);
    }


    @Override
    public String toString() {
        String resultado = "[";
        Nodo<T> actual = cabeza;
        while (actual != null) {
            resultado = resultado + actual.dato;
            if (actual.siguiente != null) resultado = resultado + ", ";
            actual = actual.siguiente;
        }
        resultado = resultado + "]";
        return resultado;
    }
}
