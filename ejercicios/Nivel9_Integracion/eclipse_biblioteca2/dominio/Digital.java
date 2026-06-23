package dominio;

import logica.VisitorLibro;

public class Digital extends Libro {
    public Digital(String codigo, String titulo, int copias) { super(codigo, titulo, copias); }
    @Override public String tipo() { return "DIGITAL"; }
    @Override public void aceptar(VisitorLibro v) { v.visitar(this); }
}
