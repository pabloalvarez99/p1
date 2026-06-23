package logica;

import dominio.Generico;
import dominio.Marca;
import dominio.Controlado;

public interface VisitorMedicamento {
    void visitar(Generico g);
    void visitar(Marca m);
    void visitar(Controlado c);
}
