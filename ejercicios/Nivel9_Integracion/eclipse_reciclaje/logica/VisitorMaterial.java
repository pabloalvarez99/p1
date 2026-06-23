package logica;

import dominio.Papel;
import dominio.Vidrio;
import dominio.Plastico;

public interface VisitorMaterial {
    void visitar(Papel p);
    void visitar(Vidrio v);
    void visitar(Plastico p);
}
