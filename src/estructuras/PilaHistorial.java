package estructuras;

import entidades.CambioPerfil;
import java.util.Stack;

/**
 * Estructura LIFO que almacena los cambios realizados sobre el perfil
 * de un usuario. Permite revertir la última modificación ("deshacer").
 *
 * Envuelve un java.util.Stack para proveer una interfaz semántica
 * acorde al dominio del sistema.
 */
public class PilaHistorial {

    // Stack interno que almacena los cambios en orden LIFO
    private Stack<CambioPerfil> pila;

    /**
     * Constructor: inicializa la pila vacía.
     */
    public PilaHistorial() {
        this.pila = new Stack<>();
    }

    /**
     * Registra un nuevo cambio en el historial (push).
     * Se llama cada vez que el usuario edita su perfil.
     *
     * @param c El cambio a registrar. No puede ser null.
     * @throws IllegalArgumentException si el cambio es null.
     */
    public void push(CambioPerfil c) {
        if (c == null) {
            throw new IllegalArgumentException("No se puede registrar un cambio nulo en el historial.");
        }
        pila.push(c);
    }

    /**
     * Extrae y retorna el último cambio registrado (pop).
     * Representa la operación "deshacer": el cambio retornado
     * contiene el valorAnterior al que se debe restaurar el campo.
     *
     * @return El CambioPerfil más reciente.
     * @throws java.util.EmptyStackException si no hay cambios para deshacer.
     */
    public CambioPerfil pop() {
        if (estaVacia()) {
            throw new java.util.EmptyStackException();
        }
        return pila.pop();
    }

    /**
     * Consulta el último cambio sin extraerlo (peek).
     * Útil para mostrar qué acción se deshará antes de confirmar.
     *
     * @return El CambioPerfil en el tope de la pila.
     * @throws java.util.EmptyStackException si la pila está vacía.
     */
    public CambioPerfil peek() {
        if (estaVacia()) {
            throw new java.util.EmptyStackException();
        }
        return pila.peek();
    }

    /**
     * Indica si la pila no contiene ningún cambio registrado.
     *
     * @return true si está vacía, false en caso contrario.
     */
    public boolean estaVacia() {
        return pila.isEmpty();
    }

    /**
     * Retorna la cantidad de cambios registrados en el historial.
     */
    public int tamanio() {
        return pila.size();
    }
}