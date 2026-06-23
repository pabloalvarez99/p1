package dominio;

import logica.ISistema;
import logica.VisitorPlan;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implementacion comun. La politica de GB efectivos varia por variante de sistema
 * (Template Method gbEfectivos). Hay TRES variantes: Normal, Tope, Promocion.
 */
public abstract class SistemaBase implements ISistema {
    private List<Plan> planes = new ArrayList<>();
    private Set<String> ruts = new HashSet<>();   // un cliente = un plan

    @Override public void agregar(Plan p) {
        if (ruts.contains(p.getRutCliente())) return;
        planes.add(p);
        ruts.add(p.getRutCliente());
    }

    @Override public void acumularConsumo(String codigo, int gb) {
        Plan p = buscarPorCodigo(codigo);
        if (p != null) p.addGb(gb);
    }

    private Plan buscarPorCodigo(String codigo) {
        for (Plan p : planes) if (p.getCodigo().equals(codigo)) return p;
        return null;
    }

    @Override public void aplicarPolitica() {
        for (Plan p : planes) p.setGb(gbEfectivos(p.getGb()));
    }

    protected abstract int gbEfectivos(int acumulado);

    @Override public void aplicar(VisitorPlan v) {
        for (Plan p : planes) p.aceptar(v);
    }

    @Override public List<Plan> getPlanes() { return planes; }
}
