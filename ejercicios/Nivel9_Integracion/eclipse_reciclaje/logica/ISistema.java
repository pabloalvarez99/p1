package logica;

import dominio.Material;
import java.util.List;

public interface ISistema {
    void agregar(Material m);
    void acumularKilos(String codigo, int kilos);
    void aplicarPolitica();
    void aplicar(VisitorMaterial v);
    List<Material> getMateriales();
}
