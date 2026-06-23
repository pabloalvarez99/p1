package dominio;

import logica.ISistema;
import logica.VisitorLibro;

import java.util.ArrayList;
import java.util.List;

public class SistemaImpl implements ISistema {
    private List<Libro> libros = new ArrayList<>();

    @Override public void agregar(Libro l) { libros.add(l); }

    @Override public void aplicar(VisitorLibro v) {
        for (Libro l : libros) l.aceptar(v);
    }

    @Override public List<Libro> getLibros() { return libros; }
}
