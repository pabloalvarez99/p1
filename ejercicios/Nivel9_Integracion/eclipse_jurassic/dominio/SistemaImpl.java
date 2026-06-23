package dominio;

import logica.ISistema;
import logica.VisitorDinosaurio;

import java.util.ArrayList;
import java.util.List;

/**
 * Guarda los dinosaurios en UNA sola lista (como exige el enunciado).
 * aplicar() recorre la lista UNA vez y deja que cada visitor haga lo suyo.
 */
public class SistemaImpl implements ISistema {
    private List<Dinosaurio> dinosaurios = new ArrayList<>();

    @Override
    public void agregar(Dinosaurio d) {
        dinosaurios.add(d);
    }

    @Override
    public void aplicar(VisitorDinosaurio v) {
        for (Dinosaurio d : dinosaurios) {
            d.aceptar(v);
        }
    }
}
