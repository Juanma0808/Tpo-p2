package interfaces;

import entidades.OfertaLaboral;
import java.util.List;

/**
 * Contrato que define las operaciones de gestion de empleo.
 *
 * Cualquier entidad que gestione ofertas laborales (como Empresa)
 * debe implementar esta interfaz, asegurando que siempre sea posible
 * publicar ofertas, consultarlas y procesar postulaciones respetando
 * el orden de llegada (cola FIFO).
 */
public interface IGestorEmpleo {

    /**
     * Publica (agrega) una nueva oferta laboral.
     * @param o La oferta a publicar. No puede ser null.
     */
    void publicarOferta(OfertaLaboral o);

    /**
     * Devuelve la lista de ofertas laborales publicadas.
     * @return Lista de OfertaLaboral activas.
     */
    List<OfertaLaboral> getOfertas();

    /**
     * Procesa la siguiente postulacion disponible en la cola de alguna oferta.
     * Respeta el orden de llegada FIFO: el primero en postularse es el primero
     * en ser procesado.
     */
    void procesarPostulacion();
}
