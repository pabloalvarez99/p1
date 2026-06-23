package dominio;

import logica.ISistema;
import logica.VisitorAutor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SistemaImpl implements ISistema {
    private List<Autor> autores = new ArrayList<>();
    private Set<String> ruts = new HashSet<>();   // un autor por rut

    @Override public void agregarAutor(Autor a) {
        if (ruts.contains(a.getRut())) return;
        autores.add(a);
        ruts.add(a.getRut());
    }

    @Override public void asignarLibro(Libro l) {
        Autor a = buscarPorCodigo(l.getCodigoAutor());
        if (a != null) a.agregarLibro(l);   // cruza libro -> autor; si no existe, ignora
    }

    private Autor buscarPorCodigo(String codigo) {
        for (Autor a : autores) if (a.getCodigo().equals(codigo)) return a;
        return null;
    }

    @Override public void aplicar(VisitorAutor v) {
        for (Autor a : autores) a.aceptar(v);
    }

    @Override public List<Autor> getAutores() { return autores; }

    /** Ranking por regalia descendente, seleccion directa. */
    @Override public List<Autor> ranking() {
        List<Autor> orden = new ArrayList<>(autores);
        for (int i = 0; i < orden.size() - 1; i++) {
            int max = indiceMax(orden, i);
            Autor tmp = orden.get(i);
            orden.set(i, orden.get(max));
            orden.set(max, tmp);
        }
        return orden;
    }

    private int indiceMax(List<Autor> lista, int desde) {
        int max = desde;
        for (int i = desde + 1; i < lista.size(); i++) {
            if (lista.get(i).regalia() > lista.get(max).regalia()) max = i;
        }
        return max;
    }
}
