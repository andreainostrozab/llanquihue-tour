package model;

public class ServicioTuristico {

    //ATRIBUTOS
    private String nombre;
    private double duracionHoras;

    //CONSTRUCTOR VACÍO
    public ServicioTuristico(){
    }

    //CONSTRUCTOR CON PARÁMETROS
    public ServicioTuristico(String nombre, double duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    //GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    //TO STRING
    @Override
    public String toString() {
        return "Servicio Turístico - " +
                "Nombre: " + nombre +
                " | Duración en horas: " + duracionHoras;
    }

    //MOSTRAR INFORMACIÓN COMÚN
    public void mostrarInformacion() {
        System.out.print("Servicio Turístico | Nombre: " + nombre
                + " | Duración: " + duracionHoras + " horas");
    }

}
