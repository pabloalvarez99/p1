package dominio;

import logica.EstrategiaPlanificacion;

public class EstrategiaPorTiempo implements EstrategiaPlanificacion {
    @Override public void planificar(Mision m) {
        System.out.println("[Tiempo] Mision " + m.getNombre() + " prioriza cronograma.");
    }
}
