package dominio;

import logica.EstrategiaPlanificacion;
import logica.ISistema;
import logica.VisitorMision;

public class SistemaImpl implements ISistema {
    private Mision[] misiones = new Mision[100];
    private int n = 0;

    @Override
    public void agregar(Mision m) {
        if (n < misiones.length) { misiones[n] = m; n++; }
    }

    @Override
    public void planificarTodas() {
        for (int i = 0; i < n; i++) {
            EstrategiaPlanificacion e = EstrategiaSelector.seleccionar(
                    misiones[i].getDuracion(), misiones[i].getPresupuesto(), misiones[i].getNivel());
            e.planificar(misiones[i]);
        }
    }

    private void aplicar(VisitorMision v) {
        for (int i = 0; i < n; i++) misiones[i].aceptar(v);
    }

    @Override
    public String estadisticas() {
        EstadisticasVisitor v = new EstadisticasVisitor();
        aplicar(v);
        return v.toString();
    }

    @Override
    public double presupuestoTotal() {
        EstadisticasVisitor v = new EstadisticasVisitor();
        aplicar(v);
        return v.getPresupuestoTotal();
    }
}
