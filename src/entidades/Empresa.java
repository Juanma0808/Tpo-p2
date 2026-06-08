package entidades;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una empresa que publica ofertas laborales en la plataforma.
 */
public class Empresa {

    private String id;
    private String nombre;
    private String sector;       // ej: "Tecnología", "Finanzas"
    private String emailContacto;
    private String descripcion;  // breve descripción de la empresa

    // Lista de ofertas publicadas por esta empresa
    private List<OfertaLaboral> ofertas;

    public Empresa(String id, String nombre, String sector, String descripcion, String emailContacto) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID de empresa no puede ser nulo o vacío.");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre de empresa no puede ser nulo o vacío.");

        this.id            = id.trim();
        this.nombre        = nombre.trim();
        this.sector        = (sector != null) ? sector.trim() : "";
        this.descripcion   = (descripcion != null) ? descripcion.trim() : "";
        this.emailContacto = (emailContacto != null) ? emailContacto.trim() : "";
        this.ofertas       = new ArrayList<>();
    }
    /**
     * Crea y registra una nueva oferta laboral publicada por esta empresa.
     */
    public void publicarOferta(OfertaLaboral oferta) {
        if (oferta == null) throw new IllegalArgumentException("La oferta no puede ser nula.");
        ofertas.add(oferta);
        System.out.println("[Empresa] " + nombre + " publicó oferta: " + oferta.getTitulo());
    }

    /**
     * Procesa la siguiente postulación en la cola FIFO de la primera oferta
     * que tenga postulaciones pendientes.
     */
    public void procesarPostulacion() {
        for (OfertaLaboral oferta : ofertas) {
            if (oferta.hayPostulaciones()) {
                Postulacion procesada = oferta.siguientePostulacion();
                procesada.setEstado("EN_REVISION");
                System.out.println("[Empresa] '" + nombre + "' proceso postulacion de '"
                        + procesada.getUsuario().getNombre()
                        + "' para '" + oferta.getTitulo() + "' → EN_REVISION");
                return;
            }
        }
        System.out.println("[Empresa] '" + nombre + "': no hay postulaciones pendientes.");
    }

    // --- Getters ---
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getSector() { return sector; }
    public String getEmailContacto() { return emailContacto; }
    public List<OfertaLaboral> getOfertas() { return ofertas; }

    @Override
    public String toString() {
        return "[Empresa] id=" + id + " | nombre=" + nombre + " | sector=" + sector;
    }
}
