package dominio;

import logica.ISistema;
import logica.VisitorBanda;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class SistemaBase implements ISistema {
    private List<Banda> bandas = new ArrayList<>();
    private Set<String> managers = new HashSet<>();   // un manager = una banda

    @Override
    public void agregar(Banda b) {
        if (managers.contains(b.getRutManager())) return;
        bandas.add(b);
        managers.add(b.getRutManager());
    }

    @Override
    public void acumularMinutos(String id, int minutos) {
        Banda b = buscarPorId(id);
        if (b != null) b.addMinutos(minutos);
    }

    private Banda buscarPorId(String id) {
        for (Banda b : bandas) {
            if (b.getId().equals(id)) return b;
        }
        return null;
    }

    @Override
    public void aplicarPolitica() {
        for (Banda b : bandas) b.setMinutos(minutosEfectivos(b.getMinutos()));
    }

    protected abstract int minutosEfectivos(int acumulado);

    @Override
    public void aplicar(VisitorBanda v) {
        for (Banda b : bandas) b.aceptar(v);
    }

    @Override
    public List<Banda> getBandas() { return bandas; }

    /** Ranking por cachet descendente, por seleccion directa (sin sort, sin ciclo anidado). */
    @Override
    public List<Banda> ranking() {
        List<Banda> orden = new ArrayList<>(bandas);
        for (int i = 0; i < orden.size() - 1; i++) {
            int max = indiceMax(orden, i);
            Banda tmp = orden.get(i);
            orden.set(i, orden.get(max));
            orden.set(max, tmp);
        }
        return orden;
    }

    private int indiceMax(List<Banda> lista, int desde) {
        int max = desde;
        for (int i = desde + 1; i < lista.size(); i++) {
            if (lista.get(i).getCachet() > lista.get(max).getCachet()) max = i;
        }
        return max;
    }
}
