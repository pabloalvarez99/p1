package dominio;

import logica.EstrategiaPlanificacion;

public class EstrategiaPorRiesgo implements EstrategiaPlanificacion {
    @Override public void planificar(Mision m) {
        System.out.println("[Riesgo] Mision " + m.getNombre() + " evaluada por peligro.");
    }
}
