package interfaces;

import entidades.OfertaLaboral;
import java.util.List;

/*
 * Contrato que define las operaciones de gestion de empleo.
 */
public interface IGestorEmpleo {

    /*
     * Publica (agrega) una nueva oferta laboral.
     */
    void publicarOferta(OfertaLaboral o);

    /*
     * Devuelve la lista de ofertas laborales publicadas.
     */
    List<OfertaLaboral> getOfertas();

    /*
     * Procesa la siguiente postulacion disponible en la cola de alguna oferta.
     */
    void procesarPostulacion();
}
