package logica;

import dominio.Perro;
import dominio.Gato;
import dominio.Exotico;

public interface VisitorPaciente {
    void visitar(Perro p);
    void visitar(Gato g);
    void visitar(Exotico e);
}
