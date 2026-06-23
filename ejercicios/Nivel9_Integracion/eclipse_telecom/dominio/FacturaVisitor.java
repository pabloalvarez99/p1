package dominio;

import logica.VisitorPlan;

/**
 * Factura por plan. Movil: 100*gb (sobrepaso: si gb>gbIncluidos, +200 por cada GB extra);
 * Fibra: 30*gb (cargo fijo de red ya incluido en gb efectivo); Prepago: 150*gb.
 * Acumula total + total Fibra. Filtros dentro del visitar, sin instanceof.
 */
public class FacturaVisitor implements VisitorPlan {
    private double total = 0;
    private double totalFibra = 0;

    @Override public void visitar(Movil m) {
        double inc = 100.0 * m.getGb();
        int extra = m.getGb() - m.getGbIncluidos();
        if (extra > 0) inc += 200.0 * extra;   // sobrepaso
        total += inc;
    }

    @Override public void visitar(Fibra f) {
        double inc = 30.0 * f.getGb();
        total += inc;
        totalFibra += inc;
    }

    @Override public void visitar(Prepago p) {
        total += 150.0 * p.getGb();
    }

    public double getTotal() { return total; }
    public double getTotalFibra() { return totalFibra; }
}
