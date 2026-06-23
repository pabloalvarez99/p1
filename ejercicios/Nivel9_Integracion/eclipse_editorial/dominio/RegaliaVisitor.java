package dominio;

import logica.VisitorAutor;

/**
 * Acumula regalia total + regalia solo de novelistas. La regalia de cada autor
 * es polimorfica (factor por tipo). Sin instanceof.
 */
public class RegaliaVisitor implements VisitorAutor {
    private double total = 0;
    private double totalNovelistas = 0;

    @Override public void visitar(Novelista n) { double r = n.regalia(); total += r; totalNovelistas += r; }
    @Override public void visitar(Tecnico t)   { total += t.regalia(); }
    @Override public void visitar(Poeta p)     { total += p.regalia(); }

    public double getTotal() { return total; }
    public double getTotalNovelistas() { return totalNovelistas; }
}
