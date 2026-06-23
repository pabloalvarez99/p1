package dominio;

import logica.ISistema;
import logica.VisitorJugador;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class SistemaBase implements ISistema {
    private List<Jugador> jugadores = new ArrayList<>();
    private Set<String> ruts = new HashSet<>();   // un jugador por rut

    @Override public void agregar(Jugador j) {
        if (ruts.contains(j.getRut())) return;
        jugadores.add(j);
        ruts.add(j.getRut());
    }

    @Override public void acumularPartidas(String codigo, int n) {
        Jugador j = buscarPorCodigo(codigo);
        if (j != null) j.addPartidas(n);
    }

    private Jugador buscarPorCodigo(String codigo) {
        for (Jugador j : jugadores) if (j.getCodigo().equals(codigo)) return j;
        return null;
    }

    @Override public void aplicarPolitica() {
        for (Jugador j : jugadores) j.setPartidas(partidasEfectivas(j.getPartidas()));
    }

    protected abstract int partidasEfectivas(int acumulado);

    @Override public void aplicar(VisitorJugador v) {
        for (Jugador j : jugadores) j.aceptar(v);
    }

    @Override public List<Jugador> getJugadores() { return jugadores; }

    /** Ranking por premio descendente, seleccion directa (sin sort, sin ciclo anidado). */
    @Override public List<Jugador> ranking() {
        List<Jugador> orden = new ArrayList<>(jugadores);
        for (int i = 0; i < orden.size() - 1; i++) {
            int max = indiceMax(orden, i);
            Jugador tmp = orden.get(i);
            orden.set(i, orden.get(max));
            orden.set(max, tmp);
        }
        return orden;
    }

    private int indiceMax(List<Jugador> lista, int desde) {
        int max = desde;
        for (int i = desde + 1; i < lista.size(); i++) {
            if (lista.get(i).getPremio() > lista.get(max).getPremio()) max = i;
        }
        return max;
    }
}
