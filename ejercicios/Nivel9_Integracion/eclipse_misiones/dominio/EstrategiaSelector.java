package dominio;

import logica.EstrategiaPlanificacion;

public class EstrategiaSelector {
    public static EstrategiaPlanificacion seleccionar(int duracion, double presupuesto, String nivel) {
        if (nivel.equalsIgnoreCase("ALTO")) return new EstrategiaPorRiesgo();
        if (presupuesto > 50000) return new EstrategiaPorRecursos();
        if (duracion < 100) return new EstrategiaPorTiempo();
        return new EstrategiaPorRecursos();   // por defecto
    }
}
