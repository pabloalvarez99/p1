package logica;

import dominio.Cuenta;

public interface ISistemaBanco {
    void agregarCuenta(Cuenta c);
    void aplicarComision();
    double saldoTotal();
    String reporte();
}
