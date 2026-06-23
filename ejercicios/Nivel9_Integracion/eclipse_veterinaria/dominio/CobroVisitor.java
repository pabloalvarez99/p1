package dominio;

import logica.VisitorPaciente;

/**
 * Cobro por consultas. Perro: 8000*consultas (perros grandes >=30kg: 10000*consultas);
 * Gato: 6000*consultas; Exotico: 15000*consultas (recargo CITES). Conteo por tipo + total.
 * Filtros dentro del visitar, sin instanceof.
 */
public class CobroVisitor implements VisitorPaciente {
    private double total = 0;
    private double totalPerrosGrandes = 0;
    private int perros = 0, gatos = 0, exoticos = 0;

    @Override public void visitar(Perro p) {
        boolean grande = p.getPesoKg() >= 30;
        double inc = (grande ? 10000.0 : 8000.0) * p.getConsultas();
        total += inc;
        if (grande) totalPerrosGrandes += inc;
        perros++;
    }

    @Override public void visitar(Gato g) {
        total += 6000.0 * g.getConsultas();
        gatos++;
    }

    @Override public void visitar(Exotico e) {
        total += 15000.0 * e.getConsultas();
        exoticos++;
    }

    public double getTotal() { return total; }
    public double getTotalPerrosGrandes() { return totalPerrosGrandes; }
    public String conteo() { return "Perros: " + perros + ", Gatos: " + gatos + ", Exoticos: " + exoticos; }
}
