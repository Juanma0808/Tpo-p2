package interfaces;

import model.OfertaLaboral;
import tda.Lista;

public interface IGestorEmpleo {

	//Agrega oferta al final de la lista de la empresa
    void publicarOferta(OfertaLaboral o);
    
    //Devuelve la lista de ofertas laborales publicadas por la empresa.
    Lista<OfertaLaboral> getOfertas();
    
    //Procesa la siguiente postulacion en la cola FIFO de la primera oferta que tenga postulaciones pendientes.
    void procesarPostulacion();
}
