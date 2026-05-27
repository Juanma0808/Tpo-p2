package entidades;

import estructuras.PilaHistorial;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un profesional registrado en la plataforma.
 * Contiene su información laboral, red de contactos y
 * su historial de cambios de perfil para soporte de "deshacer".
 */
public class Usuario {

    // Identificador único del usuario (ej: "u-001"). Inmutable.
    private String id;

    // Nombre completo del profesional
    private String nombreCompleto;

    // Correo electrónico de contacto
    private String email;

    // Especialidad principal (ej: "Backend", "DevOps", "Data")
    private String especialidad;

    // Historial de cambios de perfil para soporte de deshacer (Pila LIFO)
    private PilaHistorial historialCambios;

    // Historial laboral del usuario (descripción textual de experiencias)
    private String historialLaboral;

    /**
     * Constructor que registra un nuevo usuario en el sistema.
     *
     * @param id              Identificador único. No puede ser null ni vacío.
     * @param nombreCompleto  Nombre completo. No puede ser null ni vacío.
     * @param email           Email válido. No puede ser null ni vacío.
     * @param especialidad    Especialidad profesional. No puede ser null ni vacío.
     * @throws IllegalArgumentException si algún parámetro obligatorio es inválido.
     */
    public Usuario(String id, String nombreCompleto, String email, String especialidad) {
        // Validación de Robustez
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de usuario no puede ser nulo o vacío.");
        }
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo no puede ser nulo o vacío.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El email no puede ser nulo o vacío.");
        }
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad no puede ser nula o vacía.");
        }

        this.id = id.trim();
        this.nombreCompleto = nombreCompleto.trim();
        this.email = email.trim();
        this.especialidad = especialidad.trim();
        this.historialLaboral = "";
        this.historialCambios = new PilaHistorial();
    }

    /**
     * Registra al usuario (operación semántica del sistema).
     * En esta versión base confirma que el objeto fue creado correctamente.
     */
    public void registrar() {
        System.out.println("[Sistema] Usuario registrado: " + id + " - " + nombreCompleto);
    }

    /**
     * Modifica un campo del perfil y guarda el cambio en la pila de historial.
     * Permite luego revertir la modificación con deshacerCambio().
     *
     * @param campo     Nombre del campo a modificar ("email", "especialidad", "nombreCompleto", "historialLaboral").
     * @param valor     Nuevo valor para el campo. No puede ser null.
     * @throws IllegalArgumentException si el campo no es reconocido o el valor es null.
     */
    public void editarPerfil(String campo, String valor) {
        if (campo == null || campo.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del campo no puede ser nulo o vacío.");
        }
        if (valor == null) {
            throw new IllegalArgumentException("El nuevo valor no puede ser nulo.");
        }

        String valorPrevio;

        // Determinamos cuál es el valor anterior según el campo indicado
        switch (campo.trim().toLowerCase()) {
            case "email":
                valorPrevio = this.email;
                this.email = valor.trim();
                break;
            case "especialidad":
                valorPrevio = this.especialidad;
                this.especialidad = valor.trim();
                break;
            case "nombrecompleto":
                valorPrevio = this.nombreCompleto;
                this.nombreCompleto = valor.trim();
                break;
            case "historiallaboral":
                valorPrevio = this.historialLaboral;
                this.historialLaboral = valor.trim();
                break;
            default:
                throw new IllegalArgumentException("Campo no reconocido: '" + campo + "'.");
        }

        // Guardamos el cambio en la pila para poder deshacerlo
        CambioPerfil cambio = new CambioPerfil(campo.trim().toLowerCase(), valorPrevio, valor.trim());
        historialCambios.push(cambio);

        System.out.println("[Perfil] Campo '" + campo + "' actualizado en usuario " + id);
    }

    /**
     * Deshace la última modificación realizada en el perfil (pop de la pila).
     * Restaura el campo al valor que tenía antes del último cambio.
     *
     * @throws IllegalStateException si no hay cambios para deshacer.
     */
    public void deshacerCambio() {
        if (historialCambios.estaVacia()) {
            throw new IllegalStateException("No hay cambios en el historial para deshacer.");
        }

        CambioPerfil ultimoCambio = historialCambios.pop();
        String campo = ultimoCambio.getCampo();
        String valorRestaurado = ultimoCambio.getValorAnterior();

        // Restauramos el campo directamente sin volver a registrar en la pila
        switch (campo) {
            case "email":
                this.email = valorRestaurado;
                break;
            case "especialidad":
                this.especialidad = valorRestaurado;
                break;
            case "nombrecompleto":
                this.nombreCompleto = valorRestaurado;
                break;
            case "historiallaboral":
                this.historialLaboral = valorRestaurado;
                break;
        }

        System.out.println("[Deshacer] Campo '" + campo + "' revertido a: '" + valorRestaurado + "'");
    }

    /**
     * Retorna la lista de habilidades del usuario.
     * Por ahora retorna lista vacía; se integrará con ArbolHabilidades.
     */
    public List<String> getHabilidades() {
        return new ArrayList<>();
    }

    // --- Getters y Setters básicos ---

    public String getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getEmail() { return email; }
    public String getEspecialidad() { return especialidad; }
    public String getHistorialLaboral() { return historialLaboral; }
    public PilaHistorial getHistorialCambios() { return historialCambios; }

    @Override
    public String toString() {
        return "[Usuario] id=" + id + " | nombre=" + nombreCompleto
                + " | email=" + email + " | especialidad=" + especialidad;
    }
}