package dominio;

import logica.VisitorPaciente;

public class Perro extends Paciente {
    private int pesoKg;

    public Perro(String codigo, String rut, String nombre, int pesoKg) {
        super(codigo, rut, nombre);
        this.pesoKg = pesoKg;
    }

    public int getPesoKg() { return pesoKg; }

    @Override public String tipo() { return "PERRO"; }
    @Override public void aceptar(VisitorPaciente v) { v.visitar(this); }
}
