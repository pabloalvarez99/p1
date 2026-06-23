package dominio;

import logica.VisitorMaterial;

public class Plastico extends Material {
    private int tipoPET;

    public Plastico(String codigo, String rut, String nombre, int tipoPET) {
        super(codigo, rut, nombre);
        this.tipoPET = tipoPET;
    }

    public int getTipoPET() { return tipoPET; }

    @Override public String tipo() { return "PLASTICO"; }
    @Override public void aceptar(VisitorMaterial v) { v.visitar(this); }
}
