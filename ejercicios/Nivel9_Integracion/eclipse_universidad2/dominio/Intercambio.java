package dominio;

import logica.VisitorEstudiante;

public class Intercambio extends Estudiante {
    public Intercambio(String id, String rut, String nombre, String facultad) { super(id, rut, nombre, facultad); }
    @Override public String tipo() { return "INTERCAMBIO"; }
    @Override public double factorBeca() { return 0.5; }      // 50% beca
    @Override public void aceptar(VisitorEstudiante v) { v.visitar(this); }
}
