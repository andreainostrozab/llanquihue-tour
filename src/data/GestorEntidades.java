package data;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import model.Registrable;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;
import model.Direccion;
import util.IdInvalidoException;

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

    // CARGAR ENTIDADES DESDE EL ARCHIVO
    public void cargarEntidadesDesdeTxt(String rutaArchivo) {
        listaEntidades.clear();

        try (BufferedReader lector =
                     new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(";", -1);

                try {
                    switch (datos[0].trim().toUpperCase()) {
                        case "GUIA": {
                            if (datos.length != 7) {
                                System.out.println("Línea de guía inválida: " + linea);
                                continue;
                            }

                            int numero = Integer.parseInt(datos[5].trim());
                            Direccion direccion = new Direccion(
                                    datos[4].trim(),
                                    numero,
                                    datos[6].trim()
                            );

                            listaEntidades.add(new GuiaTuristico(
                                    datos[1].trim(),
                                    datos[2].trim(),
                                    datos[3].trim(),
                                    direccion
                            ));
                            break;
                        }

                        case "VEHICULO":
                            if (datos.length != 5) {
                                System.out.println("Línea de vehículo inválida: " + linea);
                                continue;
                            }
                            int capacidad = Integer.parseInt(datos[4].trim());
                            listaEntidades.add(new Vehiculo(
                                    datos[1].trim(),
                                    datos[2].trim(),
                                    datos[3].trim(),
                                    capacidad
                            ));
                            break;

                        case "COLABORADOR":
                            if (datos.length != 4) {
                                System.out.println("Línea de colaborador inválida: " + linea);
                                continue;
                            }
                            listaEntidades.add(new ColaboradorExterno(
                                    datos[1].trim(),
                                    datos[2].trim(),
                                    datos[3].trim()
                            ));
                            break;

                        default:
                            System.out.println("Tipo de entidad desconocido: " + linea);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("La capacidad debe ser un número: " + linea);
                } catch (IdInvalidoException e) {
                    System.out.println("Línea omitida: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + rutaArchivo);
        }
    }

    // BUSCAR GUÍAS POR ESPECIALIDAD
    public ArrayList<GuiaTuristico> buscarGuiasPorEspecialidad(String especialidad) {
        ArrayList<GuiaTuristico> resultado = new ArrayList<>();

        for (Registrable entidad : listaEntidades) {
            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;

                if (guia.getEspecialidad().equalsIgnoreCase(especialidad)) {
                    resultado.add(guia);
                }
            }
        }

        return resultado;
    }

}
