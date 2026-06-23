package dominio;

import logica.ISistema;
import logica.VisitorMaterial;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class SistemaBase implements ISistema {
    private List<Material> materiales = new ArrayList<>();
    private Set<String> proveedores = new HashSet<>();   // un proveedor = un material

    @Override
    public void agregar(Material m) {
        if (proveedores.contains(m.getRutProveedor())) return;
        materiales.add(m);
        proveedores.add(m.getRutProveedor());
    }

    @Override
    public void acumularKilos(String codigo, int kilos) {
        Material m = buscarPorCodigo(codigo);
        if (m != null) m.addKilos(kilos);
    }

    private Material buscarPorCodigo(String codigo) {
        for (Material m : materiales) {
            if (m.getCodigo().equals(codigo)) return m;
        }
        return null;
    }

    @Override
    public void aplicarPolitica() {
        for (Material m : materiales) m.setKilos(kilosEfectivos(m.getKilos()));
    }

    protected abstract int kilosEfectivos(int acumulado);

    @Override
    public void aplicar(VisitorMaterial v) {
        for (Material m : materiales) m.aceptar(v);
    }

    @Override
    public List<Material> getMateriales() { return materiales; }
}
