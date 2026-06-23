package dominio;

import logica.VisitorVehiculo;

/**
 * Calcula ganancias (punto 1). La formula es por tipo (Visitor) y el filtro
 * (autos>6 asientos, camiones<2 ton) vive dentro del visitar -> sin instanceof.
 */
public class GananciaVisitor implements VisitorVehiculo {
    private double total = 0;
    private double autosMasSeis = 0;
    private double camionesMenosDos = 0;

    @Override public void visitar(Auto a) {
        double inc = 27.0 * a.getCantAsientos() * a.getMinutos() / 5.0;
        total += inc;
        if (a.getCantAsientos() > 6) autosMasSeis += inc;
    }

    @Override public void visitar(Camion c) {
        double ton = c.getToneladas();
        double inc = (ton >= 2)
                ? 30.0 * c.getMinutos() * ton / 3.0
                : 28.0 * c.getMinutos() * ton / 4.0;
        total += inc;
        if (ton < 2) camionesMenosDos += inc;
    }

    @Override public void visitar(Moto m) {
        total += 10.0 * m.getCilindrada();   // la moto no depende de los minutos
    }

    public double getTotal() { return total; }
    public double getAutosMasSeis() { return autosMasSeis; }
    public double getCamionesMenosDos() { return camionesMenosDos; }
}
