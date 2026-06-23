package dominio;

import logica.VisitorLibro;

public class Fisico extends Libro {
    public Fisico(String codigo, String titulo, int copias) { super(codigo, titulo, copias); }
    @Override public String tipo() { return "FISICO"; }
    @Override public void aceptar(VisitorLibro v) { v.visitar(this); }
}
