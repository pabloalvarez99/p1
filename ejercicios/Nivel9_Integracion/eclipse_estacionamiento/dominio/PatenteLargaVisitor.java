package dominio;

import logica.VisitorVehiculo;

import java.util.ArrayList;
import java.util.List;

/**
 * Patente(s) mas larga(s) (punto 2). Una sola pasada: mantiene el largo maximo
 * y la lista de empates. (El enunciado dice "mas letras"; el ejemplo trata empates
 * por largo total de la patente, asi que se compara length().)
 */
public class PatenteLargaVisitor implements VisitorVehiculo {
    private int maxLargo = -1;
    private List<String> patentes = new ArrayList<>();

    @Override public void visitar(Auto a)   { considerar(a.getPatente()); }
    @Override public void visitar(Camion c) { considerar(c.getPatente()); }
    @Override public void visitar(Moto m)   { considerar(m.getPatente()); }

    private void considerar(String patente) {
        int largo = patente.length();
        if (largo > maxLargo) {
            maxLargo = largo;
            patentes.clear();
            patentes.add(patente);
        } else if (largo == maxLargo) {
            patentes.add(patente);
        }
    }

    public List<String> getPatentes() { return patentes; }
}
