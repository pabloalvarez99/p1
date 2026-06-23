package logica;

import dominio.CasaIndependiente;
import dominio.CasaCondominio;
import dominio.CasaUsoComercial;
import dominio.Departamento;
import dominio.EspacioComercial;

public interface VisitorBienRaiz {
    void visitar(CasaIndependiente c);
    void visitar(CasaCondominio c);
    void visitar(CasaUsoComercial c);
    void visitar(Departamento d);
    void visitar(EspacioComercial e);
}
