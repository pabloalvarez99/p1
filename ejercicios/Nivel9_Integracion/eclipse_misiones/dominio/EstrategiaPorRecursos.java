package dominio;

import logica.EstrategiaPlanificacion;

public class EstrategiaPorRecursos implements EstrategiaPlanificacion {
    @Override public void planificar(Mision m) {
        System.out.println("[Recursos] Mision " + m.getNombre() + " optimiza recursos.");
    }
}
