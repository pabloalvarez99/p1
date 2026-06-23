package logica;

import dominio.Fps;
import dominio.Moba;
import dominio.Estrategia;

public interface VisitorJugador {
    void visitar(Fps f);
    void visitar(Moba m);
    void visitar(Estrategia e);
}
