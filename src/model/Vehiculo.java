package model;

/**
 * Representa un vehículo de la agencia.
 */

public class Vehiculo extends RecursoAgencia implements Registrable {

    //ATRIBUTOS
    private String patente;
    private int capacidad;

    //CONTRUCTOR VACÍO
    public Vehiculo() {
        super();
    }

    //CONSTRUCTOR CON PARÁMETROS
    public Vehiculo(String id, String nombre, String patente, int capacidad) {
        super(id, nombre);
        this.patente = patente;
        this.capacidad = capacidad;
    }

    //GETTERS AND SETTERS
    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    // MOSTRAR RESUMEN
    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] ID: " + getId()
                + " | Nombre: " + getNombre()
                + " | Patente: " + patente
                + " | Capacidad: " + capacidad + " pasajeros";
    }

    //TO STRING
    @Override
    public String toString() {
        return super.toString()
                + " | Patente: " + patente
                + " | Capacidad: " + capacidad + "pasajeros" ;
    }
}
