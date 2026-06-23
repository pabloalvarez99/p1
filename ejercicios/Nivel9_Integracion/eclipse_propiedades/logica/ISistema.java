package logica;

import dominio.BienRaiz;

public interface ISistema {
    void agregar(BienRaiz b);
    void aplicar(VisitorBienRaiz v);
}
