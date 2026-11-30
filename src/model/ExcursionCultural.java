package model;

public class ExcursionCultural extends ServicioTuristico {
    //ATRIBUTOS
    private String lugarHistorico;

    //CONSTRUCTOR VACÍO
    public ExcursionCultural() {
    }

    //CONSTRUCTOR CON PARÁMETROS
    public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    //GETTERS AND SETTERS
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    //TO STRING
    @Override
    public String toString() {
        return super.toString() +
                " | Lugar histórico: " + lugarHistorico;
    }
}
