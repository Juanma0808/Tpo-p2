package tda;

/*
 * Implementacion del TDA Diccionario mediante lista enlazada propia
 * de entradas (clave, valor), sin utilizar clases de java.util.
 *
 * La busqueda, insercion y borrado recorren la lista comparando claves,
 * por lo que son O(n). Se usan arreglos/listas auxiliares propias unicamente.
 */
public class Diccionario<K, V> implements IDiccionario<K, V> {

    // Nodo que guarda un par clave-valor y enlaza al siguiente
    private static class Entrada<K, V> {
        K clave;
        V valor;
        Entrada<K, V> siguiente;

        Entrada(K clave, V valor) {
            this.clave     = clave;
            this.valor     = valor;
            this.siguiente = null;
        }
    }

    private Entrada<K, V> cabeza;
    private int           tamanio;

    public Diccionario() {
        this.cabeza  = null;
        this.tamanio = 0;
    }

    @Override
    public void insertar(K clave, V valor) {
        if (clave == null)
            throw new IllegalArgumentException("La clave no puede ser nula.");

        // si la clave ya estaba, le piso el valor y listo
        Entrada<K, V> actual = cabeza;
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                actual.valor = valor;
                return;
            }
            actual = actual.siguiente;
        }

        // si no estaba, la meto al principio (es lo mas rapido)
        Entrada<K, V> nueva = new Entrada<>(clave, valor);
        nueva.siguiente = cabeza;
        cabeza = nueva;
        tamanio++;
    }

    @Override
    public V obtener(K clave) {
        // recorro la lista buscando la clave; si no aparece, devuelvo null
        Entrada<K, V> actual = cabeza;
        while (actual != null) {
            if (actual.clave.equals(clave)) return actual.valor;
            actual = actual.siguiente;
        }
        return null;
    }

    @Override
    public boolean eliminar(K clave) {
        Entrada<K, V> actual   = cabeza;
        Entrada<K, V> anterior = null;
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                if (anterior == null) cabeza = actual.siguiente; // era la cabeza
                else anterior.siguiente = actual.siguiente;      // la salteamos
                tamanio--;
                return true;
            }
            anterior = actual;
            actual   = actual.siguiente;
        }
        return false; // no existia
    }

    @Override
    public boolean contiene(K clave) {
        return obtener(clave) != null;
    }

    @Override
    public Lista<K> claves() {
        Lista<K> lista = new Lista<>();
        Entrada<K, V> actual = cabeza;
        while (actual != null) {
            lista.agregar(actual.clave);
            actual = actual.siguiente;
        }
        return lista;
    }

    @Override
    public int longitud() {
        return tamanio;
    }

    @Override
    public boolean estaVacio() {
        return tamanio == 0;
    }
}
