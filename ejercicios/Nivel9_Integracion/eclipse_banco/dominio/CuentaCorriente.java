package dominio;

import logica.VisitorCuenta;

public class CuentaCorriente extends Cuenta {
    public CuentaCorriente(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Corriente"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}
