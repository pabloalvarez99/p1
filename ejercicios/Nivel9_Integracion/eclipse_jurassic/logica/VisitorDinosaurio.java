package logica;

import dominio.Tiranosaurio;
import dominio.Triceratops;
import dominio.Velociraptor;
import dominio.Brachiosaurus;

public interface VisitorDinosaurio {
    void visitar(Tiranosaurio t);
    void visitar(Triceratops t);
    void visitar(Velociraptor v);
    void visitar(Brachiosaurus b);
}
