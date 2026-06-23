package dominio;

import logica.ISistema;
import logica.VisitorPaciente;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SistemaImpl implements ISistema {
    private List<Paciente> pacientes = new ArrayList<>();
    private Set<String> duenos = new HashSet<>();   // un dueño = un paciente

    @Override public void agregar(Paciente p) {
        if (duenos.contains(p.getRutDueno())) return;
        pacientes.add(p);
        duenos.add(p.getRutDueno());
    }

    @Override public void acumularConsultas(String codigo, int n) {
        Paciente p = buscarPorCodigo(codigo);
        if (p != null) p.addConsultas(n);
    }

    private Paciente buscarPorCodigo(String codigo) {
        for (Paciente p : pacientes) if (p.getCodigo().equals(codigo)) return p;
        return null;
    }

    @Override public void aplicar(VisitorPaciente v) {
        for (Paciente p : pacientes) p.aceptar(v);
    }

    @Override public List<Paciente> getPacientes() { return pacientes; }
}
