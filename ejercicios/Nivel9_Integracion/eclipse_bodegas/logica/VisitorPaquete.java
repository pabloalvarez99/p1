package logica;

import dominio.Fragil;
import dominio.Refrigerado;
import dominio.Estandar;

public interface VisitorPaquete {
    void visitar(Fragil f);
    void visitar(Refrigerado r);
    void visitar(Estandar e);
}
