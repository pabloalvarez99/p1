package dominio;

import logica.VisitorAutor;

public class Novelista extends Autor {
    private int sagas;
    public Novelista(String codigo, String rut, String nombre, int sagas) { super(codigo, rut, nombre); this.sagas = sagas; }
    public int getSagas() { return sagas; }
    @Override public String tipo() { return "NOVELISTA"; }
    @Override public double factor() { return 1.0; }
    @Override public void aceptar(VisitorAutor v) { v.visitar(this); }
}
