package model;
import util.IdInvalidoException;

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
        if (id == null || id.isBlank()) {
            throw new IdInvalidoException("El ID no puede estar vacío.");
        }

        this.id = id;
        this.nombre = nombre;
    }

    //GETTERS AND SETTERS
    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IdInvalidoException("El ID no puede estar vacío.");
        }

        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //TO STRING
    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre;
    }

}
