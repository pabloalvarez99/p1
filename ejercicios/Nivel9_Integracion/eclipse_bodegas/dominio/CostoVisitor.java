package dominio;

import logica.VisitorPaquete;

public class CostoVisitor implements VisitorPaquete {
    private double total = 0;
    private double fragilesNivelMayor2 = 0;
    private double refrigeradosTempBajo0 = 0;

    @Override public void visitar(Fragil f) {
        double inc = 100.0 * f.getNivelFragilidad() * f.getDias();
        total += inc;
        if (f.getNivelFragilidad() > 2) fragilesNivelMayor2 += inc;
    }

    @Override public void visitar(Refrigerado r) {
        double inc = (r.getTemperatura() < 0) ? 200.0 * r.getDias() : 150.0 * r.getDias();
        total += inc;
        if (r.getTemperatura() < 0) refrigeradosTempBajo0 += inc;
    }

    @Override public void visitar(Estandar e) {
        total += 50.0 * e.getVolumen();   // no depende de dias
    }

    public double getTotal() { return total; }
    public double getFragilesNivelMayor2() { return fragilesNivelMayor2; }
    public double getRefrigeradosTempBajo0() { return refrigeradosTempBajo0; }
}
