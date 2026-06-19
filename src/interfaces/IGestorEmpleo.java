package interfaces;

import entidades.OfertaLaboral;
import tda.Lista;

/*
 * Contrato que define las operaciones de gestion de empleo.
 * Usa Lista propio en lugar de java.util.List.
 */
public interface IGestorEmpleo {

    void publicarOferta(OfertaLaboral o);

    /*
     * Devuelve la lista de ofertas laborales publicadas.
     * Retorna Lista<OfertaLaboral> (TDA propio) en lugar de java.util.List.
     */
    Lista<OfertaLaboral> getOfertas();

    void procesarPostulacion();
}
