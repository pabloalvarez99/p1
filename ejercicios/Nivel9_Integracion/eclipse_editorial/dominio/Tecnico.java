package dominio;

import logica.VisitorAutor;

public class Tecnico extends Autor {
    private String area;
    public Tecnico(String codigo, String rut, String nombre, String area) { super(codigo, rut, nombre); this.area = area; }
    public String getArea() { return area; }
    @Override public String tipo() { return "TECNICO"; }
    @Override public double factor() { return 1.2; }   // mejor regalia
    @Override public void aceptar(VisitorAutor v) { v.visitar(this); }
}
