package model;

public class PaseoLacustre extends ServicioTuristico {
    //ATRIBUTOS
    private String tipoEmbarcacion;

    //CONSTRUCTOR VACÍO
    public PaseoLacustre() {
    }

    //CONSTRUCTOR CON PARÁMETROS
    public PaseoLacustre(String nombre, double duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    //GETTERS AND SETTERS
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    //TO STRING
    @Override
    public String toString() {
        return super.toString() +
                " | Tipo de embarcación: " + tipoEmbarcacion;
    }

    //MOSTRAR INFORMACIÓN
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println(" | Tipo: Paseo Lacustre | Embarcación: " + tipoEmbarcacion);
    }

}
