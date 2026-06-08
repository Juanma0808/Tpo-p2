package entidades;

import java.util.Date;

/**
 * Representa la postulacion de un usuario a una oferta laboral.
 *
 * Las instancias de esta clase son los ELEMENTOS que se almacenan
 * en la Cola FIFO de OfertaLaboral. El orden de creacion (fecha)
 * determina el orden de procesamiento.
 *
 * Estados posibles del ciclo de vida:
 *   PENDIENTE → EN_REVISION → ACEPTADO / RECHAZADO
 */
public class Postulacion {

    // Identificador unico de la postulacion
    private String id;

    // Usuario que realiza la postulacion
    private Usuario usuario;

    // Oferta a la que el usuario se postula
    private OfertaLaboral oferta;

    // Fecha y hora exacta de la postulacion — determina el orden en la cola FIFO
    private Date fecha;

    // Estado actual de la postulacion en su ciclo de vida
    private String estado;

    /**
     * Crea una postulacion vinculando un usuario con una oferta laboral.
     * La fecha se registra automaticamente al momento de la creacion.
     * El estado inicial es siempre "PENDIENTE".
     *
     * @param id      Identificador unico. No puede ser null ni vacio.
     * @param usuario Usuario postulante. No puede ser null.
     * @param oferta  Oferta a la que se postula. No puede ser null.
     * @throws IllegalArgumentException si algun parametro es invalido.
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

    // --- Getters y Setter de estado ---

    public String        getId()      { return id; }
    public Usuario       getUsuario() { return usuario; }
    public OfertaLaboral getOferta()  { return oferta; }
    public Date          getFecha()   { return fecha; }
    public String        getEstado()  { return estado; }

    /**
     * Actualiza el estado de la postulacion.
     * @param estado Nuevo estado. Ej: "EN_REVISION", "ACEPTADO", "RECHAZADO".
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
