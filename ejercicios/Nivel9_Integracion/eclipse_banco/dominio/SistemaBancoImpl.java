package dominio;

import logica.ISistemaBanco;
import logica.VisitorCuenta;

public class SistemaBancoImpl implements ISistemaBanco {
    private Cuenta[] cuentas = new Cuenta[100];
    private int n = 0;

    @Override
    public void agregarCuenta(Cuenta c) {
        if (n < cuentas.length) { cuentas[n] = c; n++; }
    }

    @Override
    public void aplicarComision() {
        aplicar(new AplicarComisionVisitor());
    }

    @Override
    public double saldoTotal() {
        SumarSaldoVisitor v = new SumarSaldoVisitor();
        aplicar(v);
        return v.getTotal();
    }

    private void aplicar(VisitorCuenta v) {
        for (int i = 0; i < n; i++) cuentas[i].aceptar(v);
    }

    @Override
    public String reporte() {
        String r = "=== Cuentas ===\n";
        for (int i = 0; i < n; i++) r += cuentas[i] + "\n";
        return r;
    }
}
