package dominio;

import logica.VisitorLibro;

public class Audiolibro extends Libro {
    public Audiolibro(String codigo, String titulo, int copias) { super(codigo, titulo, copias); }
    @Override public String tipo() { return "AUDIOLIBRO"; }
    @Override public void aceptar(VisitorLibro v) { v.visitar(this); }
}
