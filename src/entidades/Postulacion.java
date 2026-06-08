package entidades;

import java.util.Date;

/*
 * Representa la postulacion de un usuario a una oferta laboral.
 */
public class Postulacion {

    private String id;
    private Usuario usuario;
    private OfertaLaboral oferta;
    private Date fecha;
    private String estado;

    /*
     * Crea una postulacion vinculando un usuario con una oferta laboral.
     */
    public Postulacion(String id, Usuario usuario, OfertaLaboral oferta) {
        if (id == null)
            throw new IllegalArgumentException("El ID de postulacion no puede ser nulo.");
        if (usuario == null)
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        if (oferta == null)
            throw new IllegalArgumentException("La oferta no puede ser nula.");

        this.id      = id;
        this.usuario = usuario;
        this.oferta  = oferta;
        this.fecha   = new Date(); // marca temporal automatica al postularse
        this.estado  = "PENDIENTE";
    }


    public String        getId()      { return id; }
    public Usuario       getUsuario() { return usuario; }
    public OfertaLaboral getOferta()  { return oferta; }
    public Date          getFecha()   { return fecha; }
    public String        getEstado()  { return estado; }

    /*
     * Actualiza el estado de la postulacion.
     */
    public void setEstado(String estado) {
        if (estado == null)
            throw new IllegalArgumentException("El estado no puede ser nulo o vacio.");
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "[Postulacion] id=" + id
                + " | usuario=" + usuario.getNombre()
                + " | oferta='" + oferta.getTitulo() + "'"
                + " | estado=" + estado
                + " | fecha=" + fecha;
    }
}
