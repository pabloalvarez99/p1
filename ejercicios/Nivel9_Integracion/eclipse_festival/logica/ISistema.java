package logica;

import dominio.Banda;
import java.util.List;

public interface ISistema {
    void agregar(Banda b);
    void acumularMinutos(String id, int minutos);
    void aplicarPolitica();
    void aplicar(VisitorBanda v);
    List<Banda> getBandas();
    List<Banda> ranking();   // bandas ordenadas por cachet desc (seleccion directa)
}
