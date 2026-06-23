package dominio;

import logica.VisitorPlan;

public class Fibra extends Plan {
    private int megasVelocidad;

    public Fibra(String codigo, String rut, String nombre, int megasVelocidad) {
        super(codigo, rut, nombre);
        this.megasVelocidad = megasVelocidad;
    }

    public int getMegasVelocidad() { return megasVelocidad; }

    @Override public String tipo() { return "FIBRA"; }
    @Override public void aceptar(VisitorPlan v) { v.visitar(this); }
}
