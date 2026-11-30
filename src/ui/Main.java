package ui;

import data.GestorServicios;

/**
 * Ejecución del programa.
 */

public class Main {
    public static void main(String[] args) {
        //TITULO CONSOLA
        System.out.println("==============================================");
        System.out.println("CATÁLOGO DE SERVICIOS TURÍSTICOS - AGENCIA LLANQUIHUE TOUR");
        System.out.println("==============================================\n");

        GestorServicios gestor = new GestorServicios();
        gestor.mostrarServiciosPrueba();
    }
}
