/*
 * Nivel 9 — Ejercicio 80: Concierto (Factory + Strategy + Visitor)
 *
 * ENUNCIADO:
 *   Leer data/entradas.txt ("tipo;comprador"). Factory crea General(20000)/
 *   Vip(50000)/Palco(100000). Visitor: aforo (conteo por tipo) + recaudación base.
 *   Strategy: precio final por comprador — Estudiante (×0.5), Tercera (×0.7),
 *   General (×1.0), elegido por selector y sumado para la recaudación final.
 *
 * SALIDA ESPERADA:
 *   === Entradas ===
 *   General (estudiante)
 *   Vip (general)
 *   Palco (general)
 *   General (tercera)
 *   Conteo -> General: 2, Vip: 1, Palco: 1
 *   Recaudacion base: $190000.0
 *   Recaudacion final: $174000.0
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio80_Concierto_Factory_Strategy_Visitor.java && java Ejercicio80_Concierto_Factory_Strategy_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio80_Concierto_Factory_Strategy_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/entradas.txt";
        Entrada[] entradas = cargar(ruta);

        AforoVisitor aforo = new AforoVisitor();
        aplicar(entradas, aforo);

        System.out.print(reporte(entradas));
        System.out.println("Conteo -> " + aforo.conteo());
        System.out.println("Recaudacion base: $" + aforo.getBase());
        System.out.println("Recaudacion final: $" + recaudacionFinal(entradas));
    }

    private static Entrada[] cargar(String ruta) throws FileNotFoundException {
        Entrada[] arr = new Entrada[500];
        int n = 0;
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            arr[n] = EntradaFactory.crear(p[0], p[1]);
            n++;
        }
        sc.close();
        return java.util.Arrays.copyOf(arr, n);
    }

    private static void aplicar(Entrada[] entradas, VisitorEntrada v) {
        for (Entrada e : entradas) e.aceptar(v);
    }

    private static String reporte(Entrada[] entradas) {
        String r = "=== Entradas ===\n";
        for (Entrada e : entradas) r += e + "\n";
        return r;
    }

    private static double recaudacionFinal(Entrada[] entradas) {
        double total = 0;
        for (Entrada e : entradas) {
            total += SelectorPrecio.seleccionar(e.getComprador()).aplicar(e.precioBase());   // Strategy
        }
        return total;
    }
}

interface VisitorEntrada {
    void visitar(General g);
    void visitar(Vip v);
    void visitar(Palco p);
}

abstract class Entrada {
    protected String comprador;
    protected Entrada(String comprador) { this.comprador = comprador; }
    public String getComprador() { return comprador; }
    public abstract String tipo();
    public abstract double precioBase();
    public abstract void aceptar(VisitorEntrada v);
    @Override public String toString() { return tipo() + " (" + comprador + ")"; }
}

class General extends Entrada {
    public General(String c) { super(c); }
    @Override public String tipo() { return "General"; }
    @Override public double precioBase() { return 20000; }
    @Override public void aceptar(VisitorEntrada v) { v.visitar(this); }
}

class Vip extends Entrada {
    public Vip(String c) { super(c); }
    @Override public String tipo() { return "Vip"; }
    @Override public double precioBase() { return 50000; }
    @Override public void aceptar(VisitorEntrada v) { v.visitar(this); }
}

class Palco extends Entrada {
    public Palco(String c) { super(c); }
    @Override public String tipo() { return "Palco"; }
    @Override public double precioBase() { return 100000; }
    @Override public void aceptar(VisitorEntrada v) { v.visitar(this); }
}

class EntradaFactory {
    public static Entrada crear(String tipo, String comprador) {
        return switch (tipo.toLowerCase()) {
            case "general" -> new General(comprador);
            case "vip"     -> new Vip(comprador);
            case "palco"   -> new Palco(comprador);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class AforoVisitor implements VisitorEntrada {
    private int general = 0, vip = 0, palco = 0;
    private double base = 0;
    @Override public void visitar(General g) { general++; base += g.precioBase(); }
    @Override public void visitar(Vip v)     { vip++;     base += v.precioBase(); }
    @Override public void visitar(Palco p)   { palco++;   base += p.precioBase(); }
    public double getBase() { return base; }
    public String conteo() { return "General: " + general + ", Vip: " + vip + ", Palco: " + palco; }
}

interface EstrategiaPrecio {
    double aplicar(double base);
}

class PrecioEstudiante implements EstrategiaPrecio { @Override public double aplicar(double base) { return base * 0.5; } }
class PrecioTercera implements EstrategiaPrecio { @Override public double aplicar(double base) { return base * 0.7; } }
class PrecioGeneral implements EstrategiaPrecio { @Override public double aplicar(double base) { return base; } }

class SelectorPrecio {
    public static EstrategiaPrecio seleccionar(String comprador) {
        return switch (comprador.toLowerCase()) {
            case "estudiante" -> new PrecioEstudiante();
            case "tercera"    -> new PrecioTercera();
            default           -> new PrecioGeneral();
        };
    }
}
