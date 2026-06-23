package dominio;

import logica.VisitorLibro;

public abstract class Libro {
    protected String codigo;
    protected String titulo;
    protected int copias;

    protected Libro(String codigo, String titulo, int copias) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.copias = copias;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public int getCopias() { return copias; }

    public abstract String tipo();
    public abstract void aceptar(VisitorLibro v);

    public String linea() {
        return tipo() + ": " + codigo + " " + titulo + " (" + copias + " copias)";
    }
}
