package model;

import java.util.Date;

/*
 * Representa un cambio realizado sobre el perfil de un usuario.
 * Es la unidad que se almacena en la pila de historial para permitir
 * la operación de "deshacer".
 */
public class CambioPerfil {

    private String campo;
    private String valorAnterior;
    private String valorNuevo;
    private Date fecha;

    public CambioPerfil(String campo, String valorAnterior, String valorNuevo) {
        // Validación de Robustez: ningún campo puede ser null o vacío
        if (campo == null || campo.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo modificado no puede ser nulo o vacío.");
        }
        if (valorAnterior == null) {
            throw new IllegalArgumentException("El valor anterior no puede ser nulo.");
        }
        if (valorNuevo == null) {
            throw new IllegalArgumentException("El nuevo valor no puede ser nulo.");
        }

        this.campo = campo.trim();
        this.valorAnterior = valorAnterior;
        this.valorNuevo = valorNuevo;
        this.fecha = new Date();
    }


    public String getCampo() {
        return campo;
    }

    public String getValorAnterior() {
        return valorAnterior;
    }

    public String getValorNuevo() {
        return valorNuevo;
    }

    public Date getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "[CambioPerfil] campo='" + campo + "' | anterior='" + valorAnterior
                + "' → nuevo='" + valorNuevo + "' | fecha=" + fecha;
    }
}
