package logica;

import dominio.Vaca;
import dominio.Gallina;
import dominio.Oveja;

public interface VisitorAnimal {
    void visitar(Vaca v);
    void visitar(Gallina g);
    void visitar(Oveja o);
}
