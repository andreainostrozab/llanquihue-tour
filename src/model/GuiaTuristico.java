package model;

/**
 * Representa a un guía turístico de la agencia.
 */

public class GuiaTuristico extends RecursoAgencia implements Registrable {

    //ATRIBUTO
    private String especialidad;
    private Direccion direccion;

    // CONSTRUCTOR VACÍO
    public GuiaTuristico() {
        super();
    }

    // CONSTRUCTOR CON PARÁMETROS
    public GuiaTuristico(String id, String nombre, String especialidad, Direccion direccion) {
        super(id, nombre);
        this.especialidad = especialidad;
        this.direccion = direccion;
    }

    //GETTER AND SETTER
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    // MOSTRAR RESUMEN
    @Override
    public String mostrarResumen() {
        return "[GUÍA] ID: " + getId()
                + " | Nombre: " + getNombre()
                + " | Especialidad: " + especialidad
                + " | Dirección: " + direccion;
    }

    //TO STRING
    @Override
    public String toString() {
        return super.toString()
                + " | Especialidad: " + especialidad
                + " | Dirección: " + direccion;
    }
}
