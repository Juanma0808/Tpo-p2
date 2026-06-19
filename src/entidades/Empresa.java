package entidades;

import interfaces.IGestorEmpleo;
import tda.ILista;
import tda.Lista;

/*
 * Representa una empresa que publica ofertas laborales en la plataforma.
 * La lista de ofertas usa el TDA Lista propio (no ArrayList de Java).
 */
public class Empresa implements IGestorEmpleo {

    private String id;
    private String nombre;
    private String sector;
    private String emailContacto;
    private String descripcion;

    /*
     * Lista de ofertas laborales publicadas por esta empresa.
     * Usa el TDA Lista propio: lista enlazada sin clases de java.util.
     */
    private ILista<OfertaLaboral> ofertas;

    public Empresa(String id, String nombre, String sector, String descripcion, String emailContacto) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID de empresa no puede ser nulo o vacio.");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre de empresa no puede ser nulo o vacio.");

        this.id            = id.trim();
        this.nombre        = nombre.trim();
        this.sector        = (sector != null)        ? sector.trim()        : "";
        this.descripcion   = (descripcion != null)   ? descripcion.trim()   : "";
        this.emailContacto = (emailContacto != null) ? emailContacto.trim() : "";
        this.ofertas       = new Lista<>(); // lista enlazada propia, sin ArrayList
    }

    /*
     * Publica una nueva oferta laboral agregandola al final de la lista.
     */
    @Override
    public void publicarOferta(OfertaLaboral oferta) {
        if (oferta == null) throw new IllegalArgumentException("La oferta no puede ser nula.");
        ofertas.agregar(oferta);  // TDA Lista: agregar al final
        System.out.println("[Empresa] " + nombre + " publico oferta: " + oferta.getTitulo());
    }

    /*
     * Procesa la siguiente postulacion en la cola FIFO de la primera oferta
     * que tenga postulaciones pendientes.
     * Recorre la lista de ofertas por indice (sin for-each de Java).
     */
    @Override
    public void procesarPostulacion() {
        // Iteracion por indice sobre el TDA Lista propio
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

    // --- Getters ---
    public String                getId()            { return id; }
    public String                getNombre()        { return nombre; }
    public String                getSector()        { return sector; }
    public String                getEmailContacto() { return emailContacto; }

    @Override
    public ILista<OfertaLaboral> getOfertas()       { return ofertas; } // retorna TDA Lista propio

    @Override
    public String toString() {
        return "[Empresa] id=" + id + " | nombre=" + nombre + " | sector=" + sector;
    }
}
