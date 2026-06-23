package dominio;

import logica.VisitorPlan;

public class Prepago extends Plan {
    private int saldo;

    public Prepago(String codigo, String rut, String nombre, int saldo) {
        super(codigo, rut, nombre);
        this.saldo = saldo;
    }

    public int getSaldo() { return saldo; }

    @Override public String tipo() { return "PREPAGO"; }
    @Override public void aceptar(VisitorPlan v) { v.visitar(this); }
}
