package dominio;

import logica.VisitorEstudiante;

public class Pregrado extends Estudiante {
    public Pregrado(String id, String rut, String nombre, String facultad) { super(id, rut, nombre, facultad); }
    @Override public String tipo() { return "PREGRADO"; }
    @Override public double factorBeca() { return 1.0; }      // paga 100%
    @Override public void aceptar(VisitorEstudiante v) { v.visitar(this); }
}
