package dominio;

import logica.VisitorMaterial;

public class Vidrio extends Material {
    private String color;

    public Vidrio(String codigo, String rut, String nombre, String color) {
        super(codigo, rut, nombre);
        this.color = color;
    }

    public String getColor() { return color; }
    public boolean esTransparente() { return color.equalsIgnoreCase("transparente"); }

    @Override public String tipo() { return "VIDRIO"; }
    @Override public void aceptar(VisitorMaterial v) { v.visitar(this); }
}
