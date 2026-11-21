package model;

public class GuiaTuristico {

    //ATRIBUTOS

    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String especialidad;
    private int aniosExperiencia;
    private Direccion direccion;

    //CONSTRUCTOR VACIO

    public GuiaTuristico(){
        this.rut = "";
        this.nombreCompleto = "";
        this.telefono = "";
        this.especialidad = "";
        this.aniosExperiencia = 0;
        this.direccion = new Direccion();
    }

    //CONSTRUCTOR CON PARAMETOS

    public GuiaTuristico(String rut, String nombreCompleto, String telefono, String especialidad, int aniosExperiencia, Direccion direccion){
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.direccion = direccion;
    }

    //GETTERS AND SETTERS

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    //TO STRING

    @Override
    public String toString(){
        return "RUT: " + rut
                + " | Nombre: " + nombreCompleto
                + " | Teléfono: " + telefono
                + " | Especialidad: " + especialidad
                + " | Años de experiencia: " + aniosExperiencia
                + " | Dirección: " + direccion;
    }
}
