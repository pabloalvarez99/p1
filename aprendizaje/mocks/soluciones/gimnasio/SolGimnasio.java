// Solución de referencia — mock-prueba2-gimnasio. Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolGimnasio {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "membresias.txt";
        ISistemaGimnasio sistema = new SistemaGimnasioImpl();
        cargar(sistema, ruta);
        System.out.print(sistema.reporte());
        System.out.println("Conteo -> " + sistema.conteo());
        System.out.println("Ingreso base: $" + sistema.ingresoBase());
        System.out.println("Ingreso con descuentos: $" + sistema.ingresoConDescuento());
    }

    private static void cargar(ISistemaGimnasio s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.agregar(MembresiaFactory.crear(p[0], p[1], p[2]));
        }
        sc.close();
    }
}

interface ISistemaGimnasio {
    void agregar(Membresia m);
    double ingresoBase();
    double ingresoConDescuento();
    String conteo();
    String reporte();
}

interface VisitorMembresia {
    void visitar(Mensual m);
    void visitar(Trimestral t);
    void visitar(Anual a);
}

abstract class Membresia {
    protected String socio;
    protected String pago;
    protected Membresia(String socio, String pago) { this.socio = socio; this.pago = pago; }
    public String getPago() { return pago; }
    public abstract String plan();
    public abstract double precioBase();
    public abstract void aceptar(VisitorMembresia v);
    @Override public String toString() { return plan() + " " + socio + " (" + pago + ")"; }
}

class Mensual extends Membresia {
    public Mensual(String s, String p) { super(s, p); }
    @Override public String plan() { return "Mensual"; }
    @Override public double precioBase() { return 25000; }
    @Override public void aceptar(VisitorMembresia v) { v.visitar(this); }
}

class Trimestral extends Membresia {
    public Trimestral(String s, String p) { super(s, p); }
    @Override public String plan() { return "Trimestral"; }
    @Override public double precioBase() { return 65000; }
    @Override public void aceptar(VisitorMembresia v) { v.visitar(this); }
}

class Anual extends Membresia {
    public Anual(String s, String p) { super(s, p); }
    @Override public String plan() { return "Anual"; }
    @Override public double precioBase() { return 220000; }
    @Override public void aceptar(VisitorMembresia v) { v.visitar(this); }
}

class MembresiaFactory {
    public static Membresia crear(String tipo, String socio, String pago) {
        return switch (tipo.toLowerCase()) {
            case "mensual"    -> new Mensual(socio, pago);
            case "trimestral" -> new Trimestral(socio, pago);
            case "anual"      -> new Anual(socio, pago);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class IngresoVisitor implements VisitorMembresia {
    private double base = 0;
    private int mensual = 0, trimestral = 0, anual = 0;
    @Override public void visitar(Mensual m)    { base += m.precioBase(); mensual++; }
    @Override public void visitar(Trimestral t) { base += t.precioBase(); trimestral++; }
    @Override public void visitar(Anual a)      { base += a.precioBase(); anual++; }
    public double getBase() { return base; }
    public String conteo() { return "Mensual: " + mensual + ", Trimestral: " + trimestral + ", Anual: " + anual; }
}

interface EstrategiaPago {
    double aplicar(double base);
}

class PagoEfectivo implements EstrategiaPago { @Override public double aplicar(double b) { return b * 0.9; } }
class PagoTransferencia implements EstrategiaPago { @Override public double aplicar(double b) { return b * 0.95; } }
class PagoTarjeta implements EstrategiaPago { @Override public double aplicar(double b) { return b; } }

class SelectorPago {
    public static EstrategiaPago seleccionar(String pago) {
        return switch (pago.toLowerCase()) {
            case "efectivo"      -> new PagoEfectivo();
            case "transferencia" -> new PagoTransferencia();
            default              -> new PagoTarjeta();
        };
    }
}

class SistemaGimnasioImpl implements ISistemaGimnasio {
    private Membresia[] membresias = new Membresia[500];
    private int n = 0;

    @Override public void agregar(Membresia m) { if (n < membresias.length) { membresias[n] = m; n++; } }

    private IngresoVisitor visitar() {
        IngresoVisitor v = new IngresoVisitor();
        for (int i = 0; i < n; i++) membresias[i].aceptar(v);
        return v;
    }

    @Override public double ingresoBase() { return visitar().getBase(); }
    @Override public String conteo() { return visitar().conteo(); }

    @Override public double ingresoConDescuento() {
        double total = 0;
        for (int i = 0; i < n; i++) {
            total += SelectorPago.seleccionar(membresias[i].getPago()).aplicar(membresias[i].precioBase());
        }
        return total;
    }

    @Override public String reporte() {
        String r = "=== Membresias ===\n";
        for (int i = 0; i < n; i++) r += membresias[i] + "\n";
        return r;
    }
}
