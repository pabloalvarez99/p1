package dominio;

import logica.ISistema;
import logica.VisitorEstudiante;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Cruza dos jerarquias: Estudiante e (la lista) y Carrera. inscribir() liga ambos
 * por id/codigo. Unicidad de estudiante por rut. Sin ciclos anidados (busquedas extraidas).
 */
public class SistemaImpl implements ISistema {
    private List<Estudiante> estudiantes = new ArrayList<>();
    private List<Carrera> carreras = new ArrayList<>();
    private Set<String> ruts = new HashSet<>();

    @Override public void agregarCarrera(Carrera c) { carreras.add(c); }

    @Override public void agregarEstudiante(Estudiante e) {
        if (ruts.contains(e.getRut())) return;   // un rut = un estudiante
        estudiantes.add(e);
        ruts.add(e.getRut());
    }

    @Override public void inscribir(String idEstudiante, String codigoCarrera) {
        Estudiante e = buscarEstudiante(idEstudiante);
        Carrera c = buscarCarrera(codigoCarrera);
        if (e != null && c != null) e.inscribir(c);   // liga las 2 jerarquias
    }

    private Estudiante buscarEstudiante(String id) {
        for (Estudiante e : estudiantes) if (e.getId().equals(id)) return e;
        return null;
    }

    private Carrera buscarCarrera(String codigo) {
        for (Carrera c : carreras) if (c.getCodigo().equals(codigo)) return c;
        return null;
    }

    @Override public void aplicar(VisitorEstudiante v) {
        for (Estudiante e : estudiantes) e.aceptar(v);
    }

    /** Carrera(s) con más inscritos (conteo cruzado), empates incluidos. */
    public List<Carrera> carrerasMasInscritos() {
        List<Carrera> res = new ArrayList<>();
        int max = -1;
        for (Carrera c : carreras) if (c.getInscritos() > max) max = c.getInscritos();
        for (Carrera c : carreras) if (c.getInscritos() == max) res.add(c);
        return res;
    }

    @Override public List<Estudiante> getEstudiantes() { return estudiantes; }
    @Override public List<Carrera> getCarreras() { return carreras; }
}
