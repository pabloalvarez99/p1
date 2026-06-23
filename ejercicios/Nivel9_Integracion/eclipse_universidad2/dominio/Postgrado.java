package dominio;

import logica.VisitorEstudiante;

public class Postgrado extends Estudiante {
    public Postgrado(String id, String rut, String nombre, String facultad) { super(id, rut, nombre, facultad); }
    @Override public String tipo() { return "POSTGRADO"; }
    @Override public double factorBeca() { return 0.8; }      // 20% beca
    @Override public void aceptar(VisitorEstudiante v) { v.visitar(this); }
}
