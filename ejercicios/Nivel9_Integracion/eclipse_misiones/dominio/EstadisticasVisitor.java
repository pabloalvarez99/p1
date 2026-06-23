package dominio;

import logica.VisitorMision;

public class EstadisticasVisitor implements VisitorMision {
    private int exploracion = 0;
    private int investigacion = 0;
    private int colonizacion = 0;
    private double presupuestoTotal = 0;

    @Override public void visitar(Exploracion e)   { exploracion++;   presupuestoTotal += e.getPresupuesto(); }
    @Override public void visitar(Investigacion i) { investigacion++; presupuestoTotal += i.getPresupuesto(); }
    @Override public void visitar(Colonizacion c)  { colonizacion++;  presupuestoTotal += c.getPresupuesto(); }

    public double getPresupuestoTotal() { return presupuestoTotal; }

    @Override
    public String toString() {
        return "Exploracion: " + exploracion + ", Investigacion: " + investigacion + ", Colonizacion: " + colonizacion;
    }
}
