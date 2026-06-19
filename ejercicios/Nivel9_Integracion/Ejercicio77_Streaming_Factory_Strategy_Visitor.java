/*
 * Nivel 9 — Ejercicio 77: Streaming (Factory + Strategy + Visitor)
 *
 * ENUNCIADO:
 *   Leer data/suscripciones.txt ("plan;cliente;periodo"). Factory crea
 *   Basico(5000)/Premium(10000)/Familiar(15000). Visitor: ingreso base mensual
 *   total + conteo por plan. Strategy: facturacion segun periodo (mensual = base,
 *   anual = base * 12 * 0.8), elegida por selector y aplicada por cliente.
 *
 * SALIDA ESPERADA:
 *   === Suscripciones ===
 *   Basico Ana (mensual)
 *   Premium Beto (anual)
 *   Familiar Cata (mensual)
 *   Premium Dani (anual)
 *   Conteo -> Basico: 1, Premium: 2, Familiar: 1
 *   Ingreso base mensual: $40000.0
 *   Facturacion:
 *   Ana: $5000.0
 *   Beto: $96000.0
 *   Cata: $15000.0
 *   Dani: $96000.0
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio77_Streaming_Factory_Strategy_Visitor.java && java Ejercicio77_Streaming_Factory_Strategy_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio77_Streaming_Factory_Strategy_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/suscripciones.txt";
        Suscripcion[] subs = cargar(ruta);

        IngresoVisitor ingreso = new IngresoVisitor();
        aplicar(subs, ingreso);

        System.out.print(reporte(subs));
        System.out.println("Conteo -> " + ingreso.conteo());
        System.out.println("Ingreso base mensual: $" + ingreso.getTotal());
        System.out.println("Facturacion:");
        imprimirFacturacion(subs);
    }

    private static Suscripcion[] cargar(String ruta) throws FileNotFoundException {
        Suscripcion[] arr = new Suscripcion[200];
        int n = 0;
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            arr[n] = SuscripcionFactory.crear(p[0], p[1], p[2]);
            n++;
        }
        sc.close();
        return java.util.Arrays.copyOf(arr, n);
    }

    private static void aplicar(Suscripcion[] subs, VisitorSuscripcion v) {
        for (Suscripcion s : subs) s.aceptar(v);
    }

    private static String reporte(Suscripcion[] subs) {
        String r = "=== Suscripciones ===\n";
        for (Suscripcion s : subs) r += s + "\n";
        return r;
    }

    private static void imprimirFacturacion(Suscripcion[] subs) {
        for (Suscripcion s : subs) {
            double monto = SelectorFactura.seleccionar(s.getPeriodo()).calcular(s.precioBase());
            System.out.println(s.getCliente() + ": $" + monto);
        }
    }
}

interface VisitorSuscripcion {
    void visitar(Basico b);
    void visitar(Premium p);
    void visitar(Familiar f);
}

abstract class Suscripcion {
    protected String cliente;
    protected String periodo;
    protected Suscripcion(String cliente, String periodo) { this.cliente = cliente; this.periodo = periodo; }
    public String getCliente() { return cliente; }
    public String getPeriodo() { return periodo; }
    public abstract String plan();
    public abstract double precioBase();
    public abstract void aceptar(VisitorSuscripcion v);
    @Override public String toString() { return plan() + " " + cliente + " (" + periodo + ")"; }
}

class Basico extends Suscripcion {
    public Basico(String c, String p) { super(c, p); }
    @Override public String plan() { return "Basico"; }
    @Override public double precioBase() { return 5000; }
    @Override public void aceptar(VisitorSuscripcion v) { v.visitar(this); }
}

class Premium extends Suscripcion {
    public Premium(String c, String p) { super(c, p); }
    @Override public String plan() { return "Premium"; }
    @Override public double precioBase() { return 10000; }
    @Override public void aceptar(VisitorSuscripcion v) { v.visitar(this); }
}

class Familiar extends Suscripcion {
    public Familiar(String c, String p) { super(c, p); }
    @Override public String plan() { return "Familiar"; }
    @Override public double precioBase() { return 15000; }
    @Override public void aceptar(VisitorSuscripcion v) { v.visitar(this); }
}

class SuscripcionFactory {
    public static Suscripcion crear(String plan, String cliente, String periodo) {
        return switch (plan.toLowerCase()) {
            case "basico"   -> new Basico(cliente, periodo);
            case "premium"  -> new Premium(cliente, periodo);
            case "familiar" -> new Familiar(cliente, periodo);
            default -> throw new IllegalArgumentException("Plan no valido: " + plan);
        };
    }
}

class IngresoVisitor implements VisitorSuscripcion {
    private double total = 0;
    private int basico = 0, premium = 0, familiar = 0;
    @Override public void visitar(Basico b)   { total += b.precioBase(); basico++; }
    @Override public void visitar(Premium p)  { total += p.precioBase(); premium++; }
    @Override public void visitar(Familiar f) { total += f.precioBase(); familiar++; }
    public double getTotal() { return total; }
    public String conteo() { return "Basico: " + basico + ", Premium: " + premium + ", Familiar: " + familiar; }
}

interface EstrategiaFactura {
    double calcular(double precioBase);
}

class FacturaMensual implements EstrategiaFactura {
    @Override public double calcular(double precioBase) { return precioBase; }
}

class FacturaAnual implements EstrategiaFactura {
    @Override public double calcular(double precioBase) { return precioBase * 12 * 0.8; }
}

class SelectorFactura {
    public static EstrategiaFactura seleccionar(String periodo) {
        return switch (periodo.toLowerCase()) {
            case "anual" -> new FacturaAnual();
            default      -> new FacturaMensual();
        };
    }
}
