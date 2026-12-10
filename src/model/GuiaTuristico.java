package model;

/**
 * Representa a un guía turístico de la agencia.
 */

public class GuiaTuristico extends RecursoAgencia implements Registrable {

    //ATRIBUTO
    private String especialidad;

    // CONSTRUCTOR VACÍO
    public GuiaTuristico() {
        super();
    }

    // CONSTRUCTOR CON PARÁMETROS
    public GuiaTuristico(String id, String nombre, String especialidad) {
        super(id, nombre);
        this.especialidad = especialidad;
    }

    //GETTER AND SETTER
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // MOSTRAR RESUMEN
    @Override
    public String mostrarResumen() {
        return "[GUÍA] ID: " + getId()
                + " | Nombre: " + getNombre()
                + " | Especialidad: " + especialidad;
    }

}
