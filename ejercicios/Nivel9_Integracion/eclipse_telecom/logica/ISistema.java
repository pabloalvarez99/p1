package logica;

import dominio.Plan;
import java.util.List;

public interface ISistema {
    void agregar(Plan p);
    void acumularConsumo(String codigo, int gb);
    void aplicarPolitica();
    void aplicar(VisitorPlan v);
    List<Plan> getPlanes();
}
