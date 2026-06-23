package logica;

import dominio.Medicamento;
import java.util.List;

public interface ISistema {
    void agregar(Medicamento m);
    void acumularVentas(String codigo, int unidades);
    void aplicarPolitica();
    void aplicar(VisitorMedicamento v);
    List<Medicamento> getMedicamentos();
}
