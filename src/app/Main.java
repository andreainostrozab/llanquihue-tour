package app;

import java.util.List;

import model.GuiaTuristico;
import service.GestorGuias;

/**
 * Ejecución del programa.
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("LLANQUIHUE TOUR - SISTEMA DE GESTIÓN MODULAR DE GUÍAS");

        GestorGuias gestor = new GestorGuias();

        System.out.println("\n1. CARGAR DATOS DESDE ARCHIVO EXTERNO");
        List<GuiaTuristico> listaGuias =
                gestor.cargarGuiasDesdeTxt("resources/guias.txt");

        System.out.println("\n2. CATÁLOGO COMPLETO DE GUÍAS");
        for (GuiaTuristico guia : listaGuias) {
            System.out.println(guia);
        }

        System.out.println("\n3. BÚSQUEDA Y FILTRADO POR ESPECIALIDAD: MONTAÑA");
        List<GuiaTuristico> guiasMontana =
                gestor.filtrarPorEspecialidad(listaGuias, "Montaña");

        for (GuiaTuristico guia : guiasMontana) {
            System.out.println(guia);
        }

        System.out.println("\n4. BÚSQUEDA Y FILTRADO POR CIUDAD: CONCEPCIÓN");
        List<GuiaTuristico> guiasConcepcion =
                gestor.filtrarPorCiudad(listaGuias, "Concepción");

        for (GuiaTuristico guia : guiasConcepcion) {
            System.out.println(guia);
        }
    }


}
