package logica;

import dominio.Libro;
import java.util.List;

public interface ISistema {
    void agregar(Libro l);
    void aplicar(VisitorLibro v);
    List<Libro> getLibros();
}
