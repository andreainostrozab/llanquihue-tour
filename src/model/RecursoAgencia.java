package model;

/**
 * Clase base para las entidades de la agencia.
 */

public abstract class RecursoAgencia {

    //ATRIBUTOS
    private String id;
    private String nombre;

    //CONSTRUCTOR VACÍO
    public RecursoAgencia() {
    }

    //CONSTRUCTOR CON PARÁMETROS
    public RecursoAgencia(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    //GETTERS AND SETTERS
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}
