package data;

import java.util.ArrayList;
import model.Registrable;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;

/**
 * Administra las entidades registrables de la agencia.
 */

public class GestorEntidades {
    // COLECCIÓN DE ENTIDADES
    private ArrayList<Registrable> listaEntidades;

    // CONSTRUCTOR
    public GestorEntidades() {
        this.listaEntidades = new ArrayList<>();
    }

    // AGREGAR UNA ENTIDAD A LA LISTA
    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(entidad);
    }

    /**
     * Crea un resumen de las entidades registradas y cuenta cada tipo.
     */

    // GENERAR RESUMEN
    public String generarResumen() {
        StringBuilder resumen = new StringBuilder("=== ENTIDADES REGISTRADAS ===\n\n");

        int totalGuias = 0;
        int totalVehiculos = 0;
        int totalColaboradores = 0;

        for (Registrable entidad : listaEntidades) {
            resumen.append(entidad.mostrarResumen()).append("\n");

            if (entidad instanceof GuiaTuristico) {
                totalGuias++;
            } else if (entidad instanceof Vehiculo) {
                totalVehiculos++;
            } else if (entidad instanceof ColaboradorExterno) {
                totalColaboradores++;
            }
        }

        resumen.append("\nTotal de guías: ").append(totalGuias);
        resumen.append("\nTotal de vehículos: ").append(totalVehiculos);
        resumen.append("\nTotal de colaboradores externos: ").append(totalColaboradores);

        return resumen.toString();
    }
}
