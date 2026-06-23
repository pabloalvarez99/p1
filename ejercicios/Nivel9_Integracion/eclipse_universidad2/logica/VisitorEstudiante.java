package logica;

import dominio.Pregrado;
import dominio.Postgrado;
import dominio.Intercambio;

public interface VisitorEstudiante {
    void visitar(Pregrado p);
    void visitar(Postgrado p);
    void visitar(Intercambio i);
}
