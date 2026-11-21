package model;

public class Direccion {

    //ATRIBUTOS

    private String calle;
    private int numero;
    private String ciudad;

    //CONSTRUCTOR VACIO

    public Direccion(){
        this.calle = "";
        this.numero = 0;
        this.ciudad = "";
    }

    //CONSTRUCTOR CON PARAMETROS

    public Direccion(String calle, int numero, String ciudad){
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
    }

    //GETTERS AND SETTERS

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }


    //TO STRING

    @Override
    public String toString(){
        return "Calle: " + calle
                + " | Numero: " + numero
                + " | Ciudad: " + ciudad;
    }
}
