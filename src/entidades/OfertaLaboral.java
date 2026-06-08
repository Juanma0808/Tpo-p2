package entidades;

import java.util.Date;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Oferta de trabajo publicada por una Empresa.
 * Las postulaciones se administran en cola FIFO (LinkedList como Queue).
 */
public class OfertaLaboral {

    private String id;
    private Empresa empresa;
    private String titulo;
    private String descripcion;
    private Date fecha;

    // Cola FIFO de postulaciones: el primero en postularse es el primero en ser atendido
    private Queue<Postulacion> postulaciones;

    public OfertaLaboral(String id, Empresa empresa, String titulo, String descripcion) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID de oferta no puede ser nulo o vacío.");
        if (empresa == null) throw new IllegalArgumentException("La empresa no puede ser nula.");
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("El título no puede ser nulo o vacío.");

        this.id = id.trim();
        this.empresa = empresa;
        this.titulo = titulo.trim();
        this.descripcion = (descripcion != null) ? descripcion.trim() : "";
        this.fecha = new Date();
        this.postulaciones = new LinkedList<>();
    }

    /**
     * Encola una nueva postulación al final de la cola FIFO.
     */
    public void agregarPostulacion(Postulacion p) {
        if (p == null) throw new IllegalArgumentException("La postulación no puede ser nula.");
        postulaciones.offer(p);
        System.out.println("[Oferta] Nueva postulación de " + p.getUsuario().getId()
                + " en oferta '" + titulo + "'");
    }

    /**
     * Desencola y retorna la postulación más antigua (FIFO).
     * @throws IllegalStateException si no hay postulaciones.
     */
    public Postulacion siguientePostulacion() {
        if (!hayPostulaciones()) throw new IllegalStateException("No hay postulaciones en cola.");
        return postulaciones.poll();
    }

    public boolean hayPostulaciones() { return !postulaciones.isEmpty(); }

    // --- Getters ---
    public String getId() { return id; }
    public Empresa getEmpresa() { return empresa; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public Date getFecha() { return fecha; }
    public Queue<Postulacion> getPostulaciones() { return postulaciones; }

    @Override
    public String toString() {
        return "[OfertaLaboral] id=" + id + " | titulo=" + titulo
                + " | empresa=" + empresa.getNombre() + " | postulaciones=" + postulaciones.size();
    }
}
