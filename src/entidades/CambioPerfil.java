package entidades;

import java.util.Date;

/**
 * Representa un cambio realizado sobre el perfil de un usuario.
 * Es la unidad que se almacena en la PilaHistorial para permitir
 * la operación de "deshacer".
 */
public class CambioPerfil {

    // Campo del perfil que fue modificado (ej: "email", "especialidad")
    private String campo;

    // Valor que tenía el campo ANTES de la modificación
    private String valorAnterior;

    // Valor que tiene el campo DESPUÉS de la modificación
    private String valorNuevo;

    // Fecha y hora en que se realizó el cambio
    private Date fecha;

    /**
     * Constructor que inicializa un cambio de perfil.
     *
     * @param campo         Nombre del campo modificado. No puede ser null ni vacío.
     * @param valorAnterior Valor previo del campo. No puede ser null.
     * @param valorNuevo    Nuevo valor del campo. No puede ser null.
     * @throws IllegalArgumentException si algún parámetro es inválido.
     */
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
        this.fecha = new Date(); // Se registra automáticamente la fecha actual
    }

    // --- Getters ---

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