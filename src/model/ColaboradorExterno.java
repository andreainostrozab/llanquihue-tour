package model;

/**
 * Representa un colaborador externo de la agencia.
 */

public class ColaboradorExterno extends RecursoAgencia implements Registrable {

    //ATRIBUTO
    private String servicioPrestado;

    //CONSTRUCTOR VACÍO
    public ColaboradorExterno() {
        super();
    }

    //CONSTRUCTOR CON PARÁMETROS
    public ColaboradorExterno(String id, String nombre, String servicioPrestado) {
        super(id, nombre);
        this.servicioPrestado = servicioPrestado;
    }

    //GETTERS AND SETTERS
    public String getServicioPrestado() {
        return servicioPrestado;
    }

    public void setServicioPrestado(String servicioPrestado) {
        this.servicioPrestado = servicioPrestado;
    }

    // MOSTRAR RESUMEN
    @Override
    public String mostrarResumen() {
        return "[COLABORADOR EXTERNO] ID: " + getId()
                + " | Nombre: " + getNombre()
                + " | Servicio prestado: " + servicioPrestado;
    }

    //TO STRING
    @Override
    public String toString() {
        return super.toString()
                + " | Servicio prestado: " + servicioPrestado;
    }
}
