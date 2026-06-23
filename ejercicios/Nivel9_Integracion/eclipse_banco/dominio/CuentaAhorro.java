package dominio;

import logica.VisitorCuenta;

public class CuentaAhorro extends Cuenta {
    public CuentaAhorro(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Ahorro"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}
