package dominio;

import logica.VisitorMaterial;

/**
 * Pago por material. Por tipo: Papel 200*kilos; Vidrio (transparente 400 / otro 250)*kilos;
 * Plastico 1000*tipoPET (NO usa kilos). Filtros dentro del visitar, sin instanceof.
 */
public class PagoVisitor implements VisitorMaterial {
    private double total = 0;
    private double papelGramajeAlto = 0;
    private double vidrioTransparente = 0;

    @Override public void visitar(Papel p) {
        double inc = 200.0 * p.getKilos();
        total += inc;
        if (p.getGramaje() > 90) papelGramajeAlto += inc;
    }

    @Override public void visitar(Vidrio v) {
        double inc = (v.esTransparente() ? 400.0 : 250.0) * v.getKilos();
        total += inc;
        if (v.esTransparente()) vidrioTransparente += inc;
    }

    @Override public void visitar(Plastico p) {
        total += 1000.0 * p.getTipoPET();   // no depende de kilos
    }

    public double getTotal() { return total; }
    public double getPapelGramajeAlto() { return papelGramajeAlto; }
    public double getVidrioTransparente() { return vidrioTransparente; }
}
