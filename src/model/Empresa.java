package model;

import interfaces.IGestorEmpleo;
import tda.Lista;

public class Empresa implements IGestorEmpleo {

    private String id;
    private String nombre;
    private String sector;
    private String emailContacto;
    private String descripcion;
    private Lista<OfertaLaboral> ofertas;

    public Empresa(String id, String nombre, String sector, String descripcion, String emailContacto) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID de empresa no puede ser nulo o vacio.");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre de empresa no puede ser nulo o vacio.");

        this.id = id.trim(); //.trim elimina espacios innecesarios
        this.nombre = nombre.trim(); //.trim elimina espacios innecesarios
        this.sector = (sector != null) ? sector.trim() : ""; //.trim elimina espacios innecesarios
        this.descripcion = (descripcion != null) ? descripcion.trim() : ""; //.trim elimina espacios innecesarios
        this.emailContacto = (emailContacto != null) ? emailContacto.trim() : "";//.trim elimina espacios innecesarios
        this.ofertas = new Lista<>();
    }

    @Override
    public void publicarOferta(OfertaLaboral oferta) {
        if (oferta == null) throw new IllegalArgumentException("La oferta no puede ser nula.");
        ofertas.agregar(oferta);
        System.out.println("[Empresa] " + nombre + " publico oferta: " + oferta.getTitulo());
    }

    @Override
    public void procesarPostulacion() {
        // Iteración por indice sobre lista de ofertas
        for (int i = 0; i < ofertas.longitud(); i++) {
            OfertaLaboral oferta = ofertas.obtener(i);
            if (oferta.hayPostulaciones()) {
                Postulacion procesada = oferta.siguientePostulacion();
                procesada.setEstado("EN_REVISION");
                System.out.println("[Empresa] '" + nombre + "' proceso postulacion de '"
                        + procesada.getUsuario().getNombre()
                        + "' para '" + oferta.getTitulo() + "' -> EN_REVISION");
                return;
            }
        }
        System.out.println("[Empresa] '" + nombre + "': no hay postulaciones pendientes.");
    }


    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getSector() { return sector; }
    public String getEmailContacto() { return emailContacto; }

    @Override
    public Lista<OfertaLaboral> getOfertas() { return ofertas; }

    @Override
    public String toString() {
        return "[Empresa] id=" + id + " | nombre=" + nombre + " | sector=" + sector;
    }
}
