package logica;

import dominio.Paquete;
import java.util.List;

public interface ISistema {
    void agregar(Paquete p);
    void acumularDias(String codigo, int dias);
    void aplicarPolitica();
    void aplicar(VisitorPaquete v);
    List<Paquete> getPaquetes();
}
