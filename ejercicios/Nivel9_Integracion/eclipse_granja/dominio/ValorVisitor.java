package dominio;

import logica.VisitorAnimal;

/**
 * Acumula valor total, valor solo de vacas, y lo necesario para el PROMEDIO de
 * unidades producidas por animal (suma de unidades + conteo). Sin instanceof.
 */
public class ValorVisitor implements VisitorAnimal {
    private int total = 0;
    private int totalVacas = 0;
    private int sumaUnidades = 0;
    private int n = 0;

    @Override public void visitar(Vaca v)    { total += v.valor(); totalVacas += v.valor(); acumular(v.getProduccion()); }
    @Override public void visitar(Gallina g) { total += g.valor(); acumular(g.getProduccion()); }
    @Override public void visitar(Oveja o)   { total += o.valor(); acumular(o.getProduccion()); }

    private void acumular(int unidades) { sumaUnidades += unidades; n++; }

    public int getTotal() { return total; }
    public int getTotalVacas() { return totalVacas; }
    public double getPromedioUnidades() { return n == 0 ? 0 : Math.round((sumaUnidades * 100.0 / n)) / 100.0; }
}
