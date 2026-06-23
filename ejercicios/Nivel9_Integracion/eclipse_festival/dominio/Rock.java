package dominio;

import logica.VisitorBanda;

public class Rock extends Banda {
    private int decibeles;

    public Rock(String id, String rut, String nombre, int decibeles) {
        super(id, rut, nombre);
        this.decibeles = decibeles;
    }

    public int getDecibeles() { return decibeles; }

    @Override public String tipo() { return "ROCK"; }
    @Override public void aceptar(VisitorBanda v) { v.visitar(this); }
}
