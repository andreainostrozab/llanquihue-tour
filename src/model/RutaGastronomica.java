package model;

public class RutaGastronomica extends ServicioTuristico {
    //ATRIBUTOS
    private int numeroDeParadas;

    //CONSTRUCTOR VACIO
    public RutaGastronomica() {
    }

    //CONSTRUCTOR CON PARÁMETROS
    public RutaGastronomica(String nombre, double duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    //GETTERS Y SETTERS
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    //TO STRING
    @Override
    public String toString() {
        return super.toString() +
                " | Número de paradas: " + numeroDeParadas;
    }

    //MOSTRAR INFORMACIÓN
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Número de paradas: " + numeroDeParadas);
    }

}
