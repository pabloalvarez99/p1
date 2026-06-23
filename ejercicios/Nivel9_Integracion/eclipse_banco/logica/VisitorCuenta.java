package logica;

import dominio.CuentaAhorro;
import dominio.CuentaCorriente;
import dominio.CuentaEmpresarial;

public interface VisitorCuenta {
    void visitar(CuentaAhorro c);
    void visitar(CuentaCorriente c);
    void visitar(CuentaEmpresarial c);
}
