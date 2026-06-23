package logica;

import dominio.Novelista;
import dominio.Tecnico;
import dominio.Poeta;

public interface VisitorAutor {
    void visitar(Novelista n);
    void visitar(Tecnico t);
    void visitar(Poeta p);
}
