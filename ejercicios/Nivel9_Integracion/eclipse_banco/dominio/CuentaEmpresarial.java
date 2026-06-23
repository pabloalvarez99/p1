package dominio;

import logica.VisitorCuenta;

public class CuentaEmpresarial extends Cuenta {
    public CuentaEmpresarial(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Empresarial"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}
