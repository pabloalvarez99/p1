package logica;

import dominio.Autor;
import dominio.Libro;
import java.util.List;

public interface ISistema {
    void agregarAutor(Autor a);
    void asignarLibro(Libro l);     // cruza libro -> autor por codigo
    void aplicar(VisitorAutor v);
    List<Autor> getAutores();
    List<Autor> ranking();          // por regalia desc, seleccion directa
}
