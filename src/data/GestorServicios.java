package data;

import java.util.ArrayList;
import java.util.List;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

/**
 * Crea la lista de servicios turísticos de ejemplo.
 * La lista es de tipo ServicioTuristico, pero guarda objetos de las tres subclases.
 */
public class GestorServicios {

    public List<ServicioTuristico> crearServicios() {
        List<ServicioTuristico> servicios = new ArrayList<>();
        servicios.add(new RutaGastronomica("Ruta del Kuchen en Frutillar", 3, 4));
        servicios.add(new RutaGastronomica("Sabores de Puerto Varas", 4, 5));
        servicios.add(new PaseoLacustre("Paseo por el Lago Llanquihue", 2, "Catamarán"));
        servicios.add(new PaseoLacustre("Navegación al amanecer", 3, "Velero"));
        servicios.add(new ExcursionCultural("Visita cultural a Frutillar", 2, "Museo Colonial Alemán"));
        servicios.add(new ExcursionCultural("Recorrido patrimonial", 3, "Iglesia del Sagrado Corazón"));
        return servicios;
    }
}
