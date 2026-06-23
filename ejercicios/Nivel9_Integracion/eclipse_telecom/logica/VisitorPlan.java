package logica;

import dominio.Movil;
import dominio.Fibra;
import dominio.Prepago;

public interface VisitorPlan {
    void visitar(Movil m);
    void visitar(Fibra f);
    void visitar(Prepago p);
}
