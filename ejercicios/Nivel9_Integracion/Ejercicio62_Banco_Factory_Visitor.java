/*
 * Nivel 9 — Ejercicio 62: Sistema bancario (Factory + Visitor + ISistema/Impl)
 *
 * ENUNCIADO:
 *   Leer data/cuentas.txt ("tipo;titular;saldo"), crear cada cuenta con
 *   CuentaFactory, aplicar una comision por tipo via Visitor, e imprimir el
 *   reporte + saldo total (el total tambien se calcula con un Visitor).
 *   El main orquesta contra el contrato ISistemaBanco (no contra la impl).
 *
 * Comisiones: Ahorro -100, Corriente -300, Empresarial -1500.
 *
 * SALIDA ESPERADA (con el data/cuentas.txt incluido):
 *   === Cuentas ===
 *   Ahorro | Ana | $900.0
 *   Corriente | Beto | $1700.0
 *   Empresarial | ACME | $3500.0
 *   Ahorro | Dora | $1400.0
 *   Saldo total: $7500.0
 *
 * EN LA PRUEBA REAL: logica/ (ISistemaBanco, VisitorCuenta, App) + dominio/
 *   (Cuenta+subtipos, CuentaFactory, *Visitor).
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio62_Banco_Factory_Visitor.java && java Ejercicio62_Banco_Factory_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio62_Banco_Factory_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/cuentas.txt";
        ISistemaBanco sistema = new SistemaBancoImpl();   // contra la interfaz
        cargar(sistema, ruta);
        sistema.aplicarComision();
        System.out.print(sistema.reporte());
        System.out.println("Saldo total: $" + sistema.saldoTotal());
    }

    private static void cargar(ISistemaBanco sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            agregar(sistema, linea);                       // sin loop anidado
        }
        sc.close();
    }

    private static void agregar(ISistemaBanco sistema, String linea) {
        String[] p = linea.split(";");
        sistema.agregarCuenta(CuentaFactory.crear(p[0], p[1], Double.parseDouble(p[2])));
    }
}

interface ISistemaBanco {
    void agregarCuenta(Cuenta c);
    void aplicarComision();
    double saldoTotal();
    String reporte();
}

class SistemaBancoImpl implements ISistemaBanco {
    private Cuenta[] cuentas = new Cuenta[100];
    private int n = 0;

    @Override
    public void agregarCuenta(Cuenta c) {
        if (n >= cuentas.length) return;
        cuentas[n] = c;
        n++;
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

    private void aplicar(VisitorCuenta v) {        // recorrido extraido
        for (int i = 0; i < n; i++) {
            cuentas[i].aceptar(v);
        }
    }

    @Override
    public String reporte() {
        String r = "=== Cuentas ===\n";
        for (int i = 0; i < n; i++) {
            r += cuentas[i] + "\n";
        }
        return r;
    }
}

class CuentaFactory {
    public static Cuenta crear(String tipo, String titular, double saldo) {
        return switch (tipo.toLowerCase()) {
            case "ahorro"      -> new CuentaAhorro(titular, saldo);
            case "corriente"   -> new CuentaCorriente(titular, saldo);
            case "empresarial" -> new CuentaEmpresarial(titular, saldo);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

abstract class Cuenta {
    protected String titular;
    protected double saldo;

    protected Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public abstract String tipo();
    public abstract void aceptar(VisitorCuenta v);

    @Override
    public String toString() {
        return tipo() + " | " + titular + " | $" + saldo;
    }
}

class CuentaAhorro extends Cuenta {
    public CuentaAhorro(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Ahorro"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}

class CuentaCorriente extends Cuenta {
    public CuentaCorriente(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Corriente"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}

class CuentaEmpresarial extends Cuenta {
    public CuentaEmpresarial(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Empresarial"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}

interface VisitorCuenta {
    void visitar(CuentaAhorro c);
    void visitar(CuentaCorriente c);
    void visitar(CuentaEmpresarial c);
}

class AplicarComisionVisitor implements VisitorCuenta {
    @Override public void visitar(CuentaAhorro c)      { c.setSaldo(c.getSaldo() - 100); }
    @Override public void visitar(CuentaCorriente c)   { c.setSaldo(c.getSaldo() - 300); }
    @Override public void visitar(CuentaEmpresarial c) { c.setSaldo(c.getSaldo() - 1500); }
}

class SumarSaldoVisitor implements VisitorCuenta {
    private double total = 0;
    @Override public void visitar(CuentaAhorro c)      { total += c.getSaldo(); }
    @Override public void visitar(CuentaCorriente c)   { total += c.getSaldo(); }
    @Override public void visitar(CuentaEmpresarial c) { total += c.getSaldo(); }
    public double getTotal() { return total; }
}
