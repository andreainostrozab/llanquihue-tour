package ui;

import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;
import model.Direccion;
import util.IdInvalidoException;

/**
 * Ejecución del programa.
 */

public class Main {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();

        // CARGAR REGISTROS INICIALES DESDE EL ARCHIVO
        gestor.cargarEntidadesDesdeTxt("resources/entidades.txt");

        boolean salir = false;

        while (!salir) {
            String opcion = JOptionPane.showInputDialog(
                    null,
                    "LLANQUIHUE TOUR - REGISTRO DE ENTIDADES\n\n"
                            + "1. Registrar guía turístico\n"
                            + "2. Registrar vehículo\n"
                            + "3. Registrar colaborador externo\n"
                            + "4. Mostrar resumen\n"
                            + "5. Buscar guía por especialidad\n"
                            + "6. Salir",
                    "Sistema Llanquihue Tour",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (opcion == null || opcion.equals("6")) {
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
            } else if (opcion.trim().equals("5")) {
                buscarGuiaPorEspecialidad(gestor);
            } else {
                JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }

    //MÉTODO PARA REGISTRAR GUÍAS
    private static void registrarGuia(GestorEntidades gestor) {
        String id = JOptionPane.showInputDialog("ID del guía:");
        if (id == null) return;
        if (id.isBlank()) {
            JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.");
            return;
        }

        String nombre = JOptionPane.showInputDialog("Nombre del guía:");
        if (nombre == null) return;

        String especialidad = JOptionPane.showInputDialog("Especialidad del guía:");
        if (especialidad == null) return;

        String calle = JOptionPane.showInputDialog("Calle del guía:");
        if (calle == null) return;

        String numeroTexto = JOptionPane.showInputDialog("Número de la dirección:");
        if (numeroTexto == null) return;

        String ciudad = JOptionPane.showInputDialog("Ciudad:");
        if (ciudad == null) return;

        try {
            int numero = Integer.parseInt(numeroTexto.trim());
            Direccion direccion = new Direccion(calle, numero, ciudad);

            GuiaTuristico guia =
                    new GuiaTuristico(id, nombre, especialidad, direccion);
            gestor.agregarEntidad(guia);

            JOptionPane.showMessageDialog(null, "Guía registrado correctamente.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    null, "El número de dirección debe ser un número.");

        } catch (IdInvalidoException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // MÉTODO PARA REGISTRAR UN VEHÍCULO
    private static void registrarVehiculo(GestorEntidades gestor) {
        // SOLICITAR LOS DATOS DEL VEHÍCULO
        String id = JOptionPane.showInputDialog("ID del vehículo:");
        if (id == null) return;
        if (id.isBlank()) {
            JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.");
            return;
        }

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
        } catch (IdInvalidoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // MÉTODO PARA REGISTRAR UN COLABORADOR EXTERNO
    private static void registrarColaboradorExterno(GestorEntidades gestor) {
        // SOLICITAR LOS DATOS DEL COLABORADOR
        String id = JOptionPane.showInputDialog("ID del colaborador:");
        if (id == null) return;
        if (id.isBlank()) {
            JOptionPane.showMessageDialog(null, "El ID no puede estar vacío.");
            return;
        }

        String nombre = JOptionPane.showInputDialog("Nombre del colaborador:");
        if (nombre == null) return;

        String servicioPrestado =
                JOptionPane.showInputDialog("Servicio que presta:");
        if (servicioPrestado == null) return;

        // CREAR Y AGREGAR EL COLABORADOR
        try {
            ColaboradorExterno colaborador =
                    new ColaboradorExterno(id, nombre, servicioPrestado);
            gestor.agregarEntidad(colaborador);

            JOptionPane.showMessageDialog(
                    null, "Colaborador externo registrado correctamente.");
        } catch (IdInvalidoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // BUSCAR GUÍAS POR ESPECIALIDAD
    private static void buscarGuiaPorEspecialidad(GestorEntidades gestor) {
        String especialidad = JOptionPane.showInputDialog("Especialidad que buscas:");
        if (especialidad == null) return;

        var guias = gestor.buscarGuiasPorEspecialidad(especialidad.trim());

        if (guias.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se encontraron guías con esa especialidad.");
            return;
        }

        StringBuilder mensaje = new StringBuilder("Guías encontradas:\n\n");

        for (GuiaTuristico guia : guias) {
            mensaje.append(guia.mostrarResumen()).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, mensaje.toString());
    }

}
