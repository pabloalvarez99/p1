package dominio;

import logica.VisitorLibro;

/**
 * Cuenta libros por tipo y suma las copias totales. Sin instanceof.
 */
public class ConteoVisitor implements VisitorLibro {
    private int fisicos = 0, digitales = 0, audiolibros = 0;
    private int totalCopias = 0;

    @Override public void visitar(Fisico f)     { fisicos++;     totalCopias += f.getCopias(); }
    @Override public void visitar(Digital d)    { digitales++;   totalCopias += d.getCopias(); }
    @Override public void visitar(Audiolibro a) { audiolibros++; totalCopias += a.getCopias(); }

    public int getTotalCopias() { return totalCopias; }
    @Override public String toString() {
        return "Fisicos: " + fisicos + ", Digitales: " + digitales + ", Audiolibros: " + audiolibros;
    }
}
