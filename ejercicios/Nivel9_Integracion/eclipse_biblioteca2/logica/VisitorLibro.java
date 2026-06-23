package logica;

import dominio.Fisico;
import dominio.Digital;
import dominio.Audiolibro;

public interface VisitorLibro {
    void visitar(Fisico f);
    void visitar(Digital d);
    void visitar(Audiolibro a);
}
