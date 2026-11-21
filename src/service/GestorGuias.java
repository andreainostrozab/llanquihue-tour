package service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.Direccion;
import model.GuiaTuristico;

/**
 * Lee y gestiona los datos desde el archivo de texto y los almacena en una lista.
 */
public class GestorGuias {
    public List<GuiaTuristico> cargarGuiasDesdeTxt(String rutaArchivo) {
        List<GuiaTuristico> listaGuias = new ArrayList<>();

        try {
            BufferedReader lector =
                    new BufferedReader(new FileReader(rutaArchivo));

            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(";");

                if (datos.length != 8) {
                    System.out.println("Línea omitida: debe tener 8 datos.");
                    continue;
                }

                try {
                    String rut = datos[0].trim();
                    String nombre = datos[1].trim();
                    String telefono = datos[2].trim();
                    String especialidad = datos[3].trim();
                    int aniosExperiencia =
                            Integer.parseInt(datos[4].trim());

                    String calle = datos[5].trim();
                    int numero = Integer.parseInt(datos[6].trim());
                    String ciudad = datos[7].trim();

                    Direccion direccion =
                            new Direccion(calle, numero, ciudad);

                    GuiaTuristico guia = new GuiaTuristico(
                            rut, nombre, telefono, especialidad,
                            aniosExperiencia, direccion
                    );

                    listaGuias.add(guia);

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Línea omitida: años de experiencia y número "
                                    + "de dirección deben ser números."
                    );
                }
            }

            lector.close();

        } catch (IOException e) {
            System.out.println(
                    "No se pudo leer el archivo: " + rutaArchivo
            );
        }

        return listaGuias;
    }

// FILTRAR POR ESPECIALIDAD

    public List<GuiaTuristico> filtrarPorEspecialidad(
            List<GuiaTuristico> listaGuias, String especialidad) {

        List<GuiaTuristico> resultado = new ArrayList<>();

        for (GuiaTuristico guia : listaGuias) {
            if (guia.getEspecialidad().equalsIgnoreCase(especialidad)) {
                resultado.add(guia);
            }
        }

        return resultado;
    }

//FILTRAR POR CIUDAD

    public List<GuiaTuristico> filtrarPorCiudad(
            List<GuiaTuristico> listaGuias, String ciudad) {

        List<GuiaTuristico> resultado = new ArrayList<>();

        for (GuiaTuristico guia : listaGuias) {
            if (guia.getDireccion().getCiudad().equalsIgnoreCase(ciudad)) {
                resultado.add(guia);
            }
        }

        return resultado;
    }
}

