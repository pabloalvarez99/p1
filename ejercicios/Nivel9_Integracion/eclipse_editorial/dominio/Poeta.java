package dominio;

import logica.VisitorAutor;

public class Poeta extends Autor {
    private int premios;
    public Poeta(String codigo, String rut, String nombre, int premios) { super(codigo, rut, nombre); this.premios = premios; }
    public int getPremios() { return premios; }
    @Override public String tipo() { return "POETA"; }
    @Override public double factor() { return 0.8; }
    @Override public void aceptar(VisitorAutor v) { v.visitar(this); }
}
