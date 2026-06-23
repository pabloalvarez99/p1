package dominio;

import logica.VisitorMaterial;

public class Papel extends Material {
    private int gramaje;

    public Papel(String codigo, String rut, String nombre, int gramaje) {
        super(codigo, rut, nombre);
        this.gramaje = gramaje;
    }

    public int getGramaje() { return gramaje; }

    @Override public String tipo() { return "PAPEL"; }
    @Override public void aceptar(VisitorMaterial v) { v.visitar(this); }
}
