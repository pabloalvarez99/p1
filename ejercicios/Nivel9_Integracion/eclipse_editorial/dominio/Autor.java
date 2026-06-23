package dominio;

import logica.VisitorAutor;

import java.util.ArrayList;
import java.util.List;

public abstract class Autor {
    protected String codigo;
    protected String rut;
    protected String nombre;
    protected List<Libro> libros = new ArrayList<>();

    protected Autor(String codigo, String rut, String nombre) {
        this.codigo = codigo;
        this.rut = rut;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public String getRut() { return rut; }
    public void agregarLibro(Libro l) { libros.add(l); }

    /** Ventas totales de todos sus libros (composicion, sin ciclo anidado externo). */
    public int ventasTotales() {
        int t = 0;
        for (Libro l : libros) t += l.getVentas();
        return t;
    }

    /** Regalia = ventas * 1000 * factor del tipo de autor. */
    public double regalia() {
        return ventasTotales() * 1000.0 * factor();
    }

    public abstract String tipo();
    public abstract double factor();
    public abstract void aceptar(VisitorAutor v);

    public String linea() {
        return tipo() + ": " + codigo + " " + nombre + " libros=" + libros.size() + " regalia=" + regalia();
    }
}
