package dominio;

import logica.ISistema;
import logica.VisitorPaquete;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class SistemaBase implements ISistema {
    private List<Paquete> paquetes = new ArrayList<>();
    private Set<String> ruts = new HashSet<>();

    @Override
    public void agregar(Paquete p) {
        if (ruts.contains(p.getRut())) return;   // un dueño = un paquete
        paquetes.add(p);
        ruts.add(p.getRut());
    }

    @Override
    public void acumularDias(String codigo, int dias) {
        Paquete p = buscarPorCodigo(codigo);
        if (p != null) p.addDias(dias);
    }

    private Paquete buscarPorCodigo(String codigo) {
        for (Paquete p : paquetes) {
            if (p.getCodigo().equals(codigo)) return p;
        }
        return null;
    }

    @Override
    public void aplicarPolitica() {
        for (Paquete p : paquetes) p.setDias(diasEfectivos(p.getDias()));
    }

    protected abstract int diasEfectivos(int acumulado);

    @Override
    public void aplicar(VisitorPaquete v) {
        for (Paquete p : paquetes) p.aceptar(v);
    }

    @Override
    public List<Paquete> getPaquetes() { return paquetes; }
}
