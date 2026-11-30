package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

public class GestorServicios {
    public void mostrarServiciosPrueba() {
        //OBJETOS RUTAS GASTRONOMICAS
        RutaGastronomica ruta1 = new RutaGastronomica("Sabores de Lebu", 4, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta del completo", 3.5, 3);

        //OBJETOS PASEO LACUSTRE
        PaseoLacustre paseo1 = new PaseoLacustre("Paseo Lago Llanquihue", 3, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Paseo Bahía Puerto Varas", 1.5, "Lancha");

        //OBJETOS EXCURSION CULTURAL
        ExcursionCultural excursion1 = new ExcursionCultural("Ruta Colonización Alemana", 4, "Museo Colonial Alemán");
        ExcursionCultural excursion2 = new ExcursionCultural("Recorrido Patrimonial Frutillar", 3, "Museo de Frutillar");

        //MENSAJES CONSOLA
        System.out.println("\n--- RUTAS GASTRONÓMICAS ---");
        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println("\n--- PASEOS LACUSTRES ---");
        System.out.println(paseo1);
        System.out.println(paseo2);

        System.out.println("\n--- EXCURSIONES CULTURALES ---");
        System.out.println(excursion1);
        System.out.println(excursion2);
    }
}
