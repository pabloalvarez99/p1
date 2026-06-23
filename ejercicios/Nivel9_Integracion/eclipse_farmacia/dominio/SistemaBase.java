package dominio;

import logica.ISistema;
import logica.VisitorMedicamento;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class SistemaBase implements ISistema {
    private List<Medicamento> medicamentos = new ArrayList<>();
    private Set<String> codigos = new HashSet<>();   // codigo unico

    @Override public void agregar(Medicamento m) {
        if (codigos.contains(m.getCodigo())) return;
        medicamentos.add(m);
        codigos.add(m.getCodigo());
    }

    @Override public void acumularVentas(String codigo, int unidades) {
        Medicamento m = buscarPorCodigo(codigo);
        if (m != null) m.addUnidades(unidades);
    }

    private Medicamento buscarPorCodigo(String codigo) {
        for (Medicamento m : medicamentos) if (m.getCodigo().equals(codigo)) return m;
        return null;
    }

    @Override public void aplicarPolitica() {
        for (Medicamento m : medicamentos) m.setUnidades(unidadesEfectivas(m.getUnidades()));
    }

    protected abstract int unidadesEfectivas(int acumulado);

    @Override public void aplicar(VisitorMedicamento v) {
        for (Medicamento m : medicamentos) m.aceptar(v);
    }

    @Override public List<Medicamento> getMedicamentos() { return medicamentos; }
}
