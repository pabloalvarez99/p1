package dominio;

import logica.VisitorBanda;

/**
 * Calcula el cachet por tipo, lo GUARDA en cada banda (visitor que muta) y acumula
 * total + total de rock "ruidosas" (decibeles >= 100). Sin instanceof.
 */
public class CachetVisitor implements VisitorBanda {
    private double total = 0;
    private double rockRuidosas = 0;

    @Override public void visitar(Rock r) {
        double inc = (r.getDecibeles() >= 100) ? 60.0 * r.getMinutos() : 50.0 * r.getMinutos();
        r.setCachet(inc);
        total += inc;
        if (r.getDecibeles() >= 100) rockRuidosas += inc;
    }

    @Override public void visitar(Jazz j) {
        double inc = 45.0 * j.getMinutos();
        j.setCachet(inc);
        total += inc;
    }

    @Override public void visitar(Electronica e) {
        double inc = 1000.0;          // cachet fijo, no depende de minutos
        e.setCachet(inc);
        total += inc;
    }

    public double getTotal() { return total; }
    public double getRockRuidosas() { return rockRuidosas; }
}
