package logica;

import dominio.Exploracion;
import dominio.Investigacion;
import dominio.Colonizacion;

public interface VisitorMision {
    void visitar(Exploracion e);
    void visitar(Investigacion i);
    void visitar(Colonizacion c);
}
