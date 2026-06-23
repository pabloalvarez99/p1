package dominio;

import logica.VisitorDinosaurio;

/**
 * Tasa de adaptacion: formula DISTINTA por especie (eso es lo que hace ideal al Visitor).
 * Rastrea el dinosaurio con el mayor valor. Valor final redondeado a 2 decimales.
 */
public class AdaptacionVisitor implements VisitorDinosaurio {
    private Dinosaurio mejor;
    private double mejorValor = Double.NEGATIVE_INFINITY;

    @Override public void visitar(Tiranosaurio t) {
        evaluar(t, t.getPeso() / Math.pow(t.getAltura(), t.getCicatrices()));
    }

    @Override public void visitar(Triceratops t) {
        double v = t.getPlantaFavorita().equalsIgnoreCase("Helechos")
                ? t.getPeso() * t.getVelocidad() / 2
                : t.getPeso() * t.getVelocidad() / 3;
        evaluar(t, v);
    }

    @Override public void visitar(Velociraptor v) {
        evaluar(v, v.getDistanciaRecorrida() / v.getVelocidad());
    }

    @Override public void visitar(Brachiosaurus b) {
        evaluar(b, (b.getAltura() - b.getLargoCuello()) * b.getPeso());
    }

    private void evaluar(Dinosaurio d, double valor) {
        if (valor > mejorValor) {
            mejorValor = valor;
            mejor = d;
        }
    }

    public Dinosaurio getMejor() { return mejor; }
    public double getMejorValor() { return Math.round(mejorValor * 100) / 100.0; }
}
