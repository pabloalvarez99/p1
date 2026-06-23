package dominio;

import logica.VisitorCuenta;

public class AplicarComisionVisitor implements VisitorCuenta {
    @Override public void visitar(CuentaAhorro c)      { c.setSaldo(c.getSaldo() - 100); }
    @Override public void visitar(CuentaCorriente c)   { c.setSaldo(c.getSaldo() - 300); }
    @Override public void visitar(CuentaEmpresarial c) { c.setSaldo(c.getSaldo() - 1500); }
}
