package ui;

import data.GestorServicios;
import java.util.List;
import model.ServicioTuristico;

/**
 * Ejecución del programa.
 */

public class Main {
    public static void main(String[] args) {
        //TITULO CONSOLA
        System.out.println("==============================================");
        System.out.println("CATÁLOGO DE SERVICIOS TURÍSTICOS - AGENCIA LLANQUIHUE TOUR");
        System.out.println("==============================================\n");

        //OBJETO GESTOR
        GestorServicios gestor = new GestorServicios();

        // RECIBIR LA LISTA DESDE EL GESTOR
        List<ServicioTuristico> listaServicios = gestor.crearServiciosPrueba();

        // RECORRER Y MOSTRAR LOS SERVICIOS
        System.out.println("SERVICIOS REGISTRADOS:");
        for (ServicioTuristico servicio : listaServicios) {
            servicio.mostrarInformacion();
        }
    }
}
