package ui;

import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;

/**
 * Ejecución del programa.
 */

public class Main {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        boolean salir = false;

        while (!salir) {
            String opcion = JOptionPane.showInputDialog(
                    null,
                    "LLANQUIHUE TOUR - REGISTRO DE ENTIDADES\n\n"
                            + "1. Registrar guía turístico\n"
                            + "2. Registrar vehículo\n"
                            + "3. Registrar colaborador externo\n"
                            + "4. Mostrar resumen\n"
                            + "5. Salir",
                    "Sistema Llanquihue Tour",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (opcion == null || opcion.equals("5")) {
                salir = true;
            } else if (opcion.equals("1")) {
                registrarGuia(gestor);
            } else if (opcion.equals("2")) {
                registrarVehiculo(gestor);
            } else if (opcion.equals("3")) {
                registrarColaboradorExterno(gestor);
            } else if (opcion.equals("4")) {
                JOptionPane.showMessageDialog(
                        null,
                        gestor.generarResumen(),
                        "Resumen de entidades",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }

    private static void registrarGuia(GestorEntidades gestor) {
        String id = JOptionPane.showInputDialog("ID del guía:");
        if (id == null) return;

        String nombre = JOptionPane.showInputDialog("Nombre del guía:");
        if (nombre == null) return;

        String especialidad = JOptionPane.showInputDialog("Especialidad del guía:");
        if (especialidad == null) return;

        gestor.agregarEntidad(new GuiaTuristico(id, nombre, especialidad));
        JOptionPane.showMessageDialog(null, "Guía registrado correctamente.");
    }

    // MÉTODO PARA REGISTRAR UN VEHÍCULO
    private static void registrarVehiculo(GestorEntidades gestor) {
        // SOLICITAR LOS DATOS DEL VEHÍCULO
        String id = JOptionPane.showInputDialog("ID del vehículo:");
        if (id == null) return;

        String nombre = JOptionPane.showInputDialog("Modelo o nombre del vehículo:");
        if (nombre == null) return;

        String patente = JOptionPane.showInputDialog("Patente del vehículo:");
        if (patente == null) return;

        String capacidadTexto = JOptionPane.showInputDialog("Capacidad de pasajeros:");
        if (capacidadTexto == null) return;

        // CONVERTIR LA CAPACIDAD Y REGISTRAR EL VEHÍCULO
        try {
            int capacidad = Integer.parseInt(capacidadTexto.trim());
            Vehiculo vehiculo = new Vehiculo(id, nombre, patente, capacidad);
            gestor.agregarEntidad(vehiculo);
            JOptionPane.showMessageDialog(null, "Vehículo registrado correctamente.");
        } catch (NumberFormatException e) {
            // AVISAR SI LA CAPACIDAD NO ES UN NÚMERO
            JOptionPane.showMessageDialog(null, "La capacidad debe ser un número.");
        }
    }

    // MÉTODO PARA REGISTRAR UN COLABORADOR EXTERNO
    private static void registrarColaboradorExterno(GestorEntidades gestor) {
        // SOLICITAR LOS DATOS DEL COLABORADOR
        String id = JOptionPane.showInputDialog("ID del colaborador:");
        if (id == null) return;

        String nombre = JOptionPane.showInputDialog("Nombre del colaborador:");
        if (nombre == null) return;

        String servicioPrestado =
                JOptionPane.showInputDialog("Servicio que presta:");
        if (servicioPrestado == null) return;

        // CREAR Y AGREGAR EL COLABORADOR
        ColaboradorExterno colaborador =
                new ColaboradorExterno(id, nombre, servicioPrestado);
        gestor.agregarEntidad(colaborador);

        JOptionPane.showMessageDialog(
                null, "Colaborador externo registrado correctamente.");
    }

}
