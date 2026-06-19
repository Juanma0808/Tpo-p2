package interfaces;

import entidades.OfertaLaboral;
import tda.ILista;

/*
 * Contrato que define las operaciones de gestion de empleo.
 * Usa ILista propio en lugar de java.util.List.
 */
public interface IGestorEmpleo {

    void publicarOferta(OfertaLaboral o);

    /*
     * Devuelve la lista de ofertas laborales publicadas.
     * Retorna ILista<OfertaLaboral> (TDA propio) en lugar de java.util.List.
     */
    ILista<OfertaLaboral> getOfertas();

    void procesarPostulacion();
}
