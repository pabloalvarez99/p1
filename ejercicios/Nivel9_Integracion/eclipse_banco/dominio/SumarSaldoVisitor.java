package dominio;

import logica.VisitorCuenta;

public class SumarSaldoVisitor implements VisitorCuenta {
    private double total = 0;
    @Override public void visitar(CuentaAhorro c)      { total += c.getSaldo(); }
    @Override public void visitar(CuentaCorriente c)   { total += c.getSaldo(); }
    @Override public void visitar(CuentaEmpresarial c) { total += c.getSaldo(); }
    public double getTotal() { return total; }
}
