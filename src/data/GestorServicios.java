package data;

import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import model.ServicioTuristico;
import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    //CREAR LISTA
    public List<ServicioTuristico> crearServiciosPrueba() {
        //COLECCIÓN POLIMÓRFICA
        List<ServicioTuristico> listaServicios = new ArrayList<>();

        //AGREGAR OBJETOS A LA COLECCIÓN
        listaServicios.add(new RutaGastronomica("Sabores de Lebu", 4.0, 5));
        listaServicios.add(new RutaGastronomica("Ruta del completo", 3.5, 3));
        listaServicios.add(new PaseoLacustre("Paseo Lago Llanquihue", 3.0, "Catamarán"));
        listaServicios.add(new PaseoLacustre("Paseo Bahía Puerto Varas", 1.5, "Lancha"));
        listaServicios.add(new ExcursionCultural("Ruta Colonización Alemana", 4.0, "Museo Colonial Alemán"));
        listaServicios.add(new ExcursionCultural("Recorrido Patrimonial Frutillar", 3.0, "Museo de Frutillar"));

        //DEVOLVER LA LISTA AL MAIN
        return listaServicios;
    }
}
