// Solución de referencia — mock-prueba2-banco-b (twist: tipo no participa). Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolBanco {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "cuentas2.txt";
        ISistemaBanco sistema = new SistemaBancoImpl();
        cargar(sistema, ruta);
        sistema.aplicarInteres();
        System.out.print(sistema.reporte());
        System.out.println("Saldo total: $" + sistema.saldoTotal());
    }

    private static void cargar(ISistemaBanco s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.agregar(CuentaFactory.crear(p[0], p[1], Double.parseDouble(p[2])));
        }
        sc.close();
    }
}

interface ISistemaBanco {
    void agregar(Cuenta c);
    void aplicarInteres();
    double saldoTotal();
    String reporte();
}

interface VisitorCuenta {
    void visitar(Ahorro a);
    void visitar(Corriente c);
    void visitar(Bloqueada b);
}

abstract class Cuenta {
    protected String titular;
    protected double saldo;
    protected Cuenta(String titular, double saldo) { this.titular = titular; this.saldo = saldo; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public abstract String tipo();
    public abstract void aceptar(VisitorCuenta v);
    @Override public String toString() { return tipo() + " " + titular + " $" + saldo; }
}

class Ahorro extends Cuenta {
    public Ahorro(String t, double s) { super(t, s); }
    @Override public String tipo() { return "Ahorro"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}

class Corriente extends Cuenta {
    public Corriente(String t, double s) { super(t, s); }
    @Override public String tipo() { return "Corriente"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}

class Bloqueada extends Cuenta {
    public Bloqueada(String t, double s) { super(t, s); }
    @Override public String tipo() { return "Bloqueada"; }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}

class CuentaFactory {
    public static Cuenta crear(String tipo, String titular, double saldo) {
        return switch (tipo.toLowerCase()) {
            case "ahorro"    -> new Ahorro(titular, saldo);
            case "corriente" -> new Corriente(titular, saldo);
            case "bloqueada" -> new Bloqueada(titular, saldo);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class AplicarInteresVisitor implements VisitorCuenta {
    @Override public void visitar(Ahorro a)    { a.setSaldo(redondear(a.getSaldo() * 1.05)); }
    @Override public void visitar(Corriente c) { c.setSaldo(redondear(c.getSaldo() * 1.02)); }
    @Override public void visitar(Bloqueada b) { /* TWIST: bloqueada NO recibe interes */ }
    private double redondear(double x) { return Math.round(x * 100) / 100.0; }
}

class SumaVisitor implements VisitorCuenta {
    private double total = 0;
    @Override public void visitar(Ahorro a)    { total += a.getSaldo(); }
    @Override public void visitar(Corriente c) { total += c.getSaldo(); }
    @Override public void visitar(Bloqueada b) { total += b.getSaldo(); }
    public double getTotal() { return total; }
}

class SistemaBancoImpl implements ISistemaBanco {
    private Cuenta[] cuentas = new Cuenta[500];
    private int n = 0;

    @Override public void agregar(Cuenta c) { if (n < cuentas.length) { cuentas[n] = c; n++; } }

    private void aplicar(VisitorCuenta v) { for (int i = 0; i < n; i++) cuentas[i].aceptar(v); }

    @Override public void aplicarInteres() { aplicar(new AplicarInteresVisitor()); }

    @Override public double saldoTotal() {
        SumaVisitor v = new SumaVisitor();
        aplicar(v);
        return v.getTotal();
    }

    @Override public String reporte() {
        String r = "=== Cuentas ===\n";
        for (int i = 0; i < n; i++) r += cuentas[i] + "\n";
        return r;
    }
}
