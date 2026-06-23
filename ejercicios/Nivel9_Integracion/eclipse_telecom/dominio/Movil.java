package dominio;

import logica.VisitorPlan;

public class Movil extends Plan {
    private int gbIncluidos;

    public Movil(String codigo, String rut, String nombre, int gbIncluidos) {
        super(codigo, rut, nombre);
        this.gbIncluidos = gbIncluidos;
    }

    public int getGbIncluidos() { return gbIncluidos; }

    @Override public String tipo() { return "MOVIL"; }
    @Override public void aceptar(VisitorPlan v) { v.visitar(this); }
}
