package logica;

import dominio.Rock;
import dominio.Jazz;
import dominio.Electronica;

public interface VisitorBanda {
    void visitar(Rock r);
    void visitar(Jazz j);
    void visitar(Electronica e);
}
