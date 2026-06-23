package dominio;

import logica.ISistema;
import logica.VisitorBienRaiz;

import java.util.ArrayList;
import java.util.List;

public class SistemaImpl implements ISistema {
    private List<BienRaiz> propiedades = new ArrayList<>();

    @Override public void agregar(BienRaiz b) { propiedades.add(b); }

    @Override public void aplicar(VisitorBienRaiz v) {
        for (BienRaiz b : propiedades) b.aceptar(v);
    }
}
