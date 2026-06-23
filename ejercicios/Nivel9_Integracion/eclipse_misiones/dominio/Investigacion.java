package dominio;

import logica.VisitorMision;

public class Investigacion extends Mision {
    public Investigacion(String n, int d, double p, String nv) { super(n, d, p, nv); }
    @Override public void aceptar(VisitorMision v) { v.visitar(this); }
}
