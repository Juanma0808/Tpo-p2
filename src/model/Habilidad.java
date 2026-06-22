package model;

import tda.Lista;

public class Habilidad {

    private String nombre;
    private String nivel;
    private Habilidad padre;
    private Lista<Habilidad> hijos;

    public Habilidad(String nombre, String nivel) {
        if (nombre == null)
            throw new IllegalArgumentException("El nombre de la habilidad no puede ser nulo.");
        if (nivel == null)
            throw new IllegalArgumentException("El nivel no puede ser nulo.");

        this.nombre = nombre.trim();
        this.nivel = nivel.trim();
        this.padre = null;
        this.hijos = new Lista<>();
    }

    //Agrega una habilidad hija a este nodo y establece el vinculo padre-hijo.
    public void agregarHijo(Habilidad hijo) {
        if (hijo == null)
            throw new IllegalArgumentException("El hijo no puede ser nulo.");
        hijo.padre = this;  
        hijos.agregar(hijo); 
    }

    //Busca una habilidad por nombre bajando por el arbol (DFS recursivo)
    public Habilidad buscar(String nombre) {
        if (this.nombre.equalsIgnoreCase(nombre)) return this; // Caso base
        //Recorre cada hijo a ver si lo encuentra él o alguno de sus descendientes
        for (int i = 0; i < hijos.longitud(); i++) {
            Habilidad encontrado = hijos.obtener(i).buscar(nombre);
            if (encontrado != null) return encontrado;
        }
        return null;
    }

    //Indica si el nodo es una hoja del arbol (no tiene hijos).
    public boolean esHoja() { return hijos.estaVacia(); }

    public String getNombre() { return nombre; }
    public String getNivel() { return nivel; }
    public Habilidad getPadre() { return padre; }
    public Lista<Habilidad> getHijos() { return hijos; }

    @Override
    public String toString() {
        return "Habilidad{nombre='" + nombre + "', nivel='" + nivel + "'}";
    }
}
