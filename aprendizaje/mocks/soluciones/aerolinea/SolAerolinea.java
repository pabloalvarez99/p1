// Solución de referencia — mock-prueba2-aerolinea. Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolAerolinea {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "vuelos.txt";
        Vuelo[] vuelos = cargar(ruta);

        OcupacionVisitor ocup = new OcupacionVisitor();
        aplicar(vuelos, ocup);

        System.out.print(reporte(vuelos));
        System.out.println("Conteo -> " + ocup.conteo());
        System.out.println("Total pasajeros: " + ocup.getTotalPax());
        imprimirPrecios(vuelos);
    }

    private static Vuelo[] cargar(String ruta) throws FileNotFoundException {
        Vuelo[] arr = new Vuelo[500];
        int n = 0;
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            arr[n] = VueloFactory.crear(p[0], p[1], Integer.parseInt(p[2]), p[3]);
            n++;
        }
        sc.close();
        return java.util.Arrays.copyOf(arr, n);
    }

    private static void aplicar(Vuelo[] vuelos, VisitorVuelo v) {
        for (Vuelo x : vuelos) x.aceptar(v);
    }

    private static String reporte(Vuelo[] vuelos) {
        String r = "=== Vuelos ===\n";
        for (Vuelo x : vuelos) r += x + "\n";
        return r;
    }

    private static void imprimirPrecios(Vuelo[] vuelos) {
        for (Vuelo x : vuelos) {
            double precio = SelectorTarifa.seleccionar(x.getTemporada()).precio(x.precioBase());
            System.out.println("Precio " + x.getCodigo() + ": $" + precio);
        }
    }
}

interface VisitorVuelo {
    void visitar(Nacional n);
    void visitar(Internacional i);
    void visitar(Carga c);
}

abstract class Vuelo {
    protected String codigo;
    protected int pasajeros;
    protected String temporada;
    protected Vuelo(String codigo, int pasajeros, String temporada) {
        this.codigo = codigo; this.pasajeros = pasajeros; this.temporada = temporada;
    }
    public String getCodigo() { return codigo; }
    public int getPasajeros() { return pasajeros; }
    public String getTemporada() { return temporada; }
    public abstract String tipo();
    public abstract double precioBase();
    public abstract void aceptar(VisitorVuelo v);
    @Override public String toString() { return tipo() + " " + codigo + " (" + pasajeros + " pax)"; }
}

class Nacional extends Vuelo {
    public Nacional(String c, int p, String t) { super(c, p, t); }
    @Override public String tipo() { return "Nacional"; }
    @Override public double precioBase() { return 50000; }
    @Override public void aceptar(VisitorVuelo v) { v.visitar(this); }
}

class Internacional extends Vuelo {
    public Internacional(String c, int p, String t) { super(c, p, t); }
    @Override public String tipo() { return "Internacional"; }
    @Override public double precioBase() { return 200000; }
    @Override public void aceptar(VisitorVuelo v) { v.visitar(this); }
}

class Carga extends Vuelo {
    public Carga(String c, int p, String t) { super(c, p, t); }
    @Override public String tipo() { return "Carga"; }
    @Override public double precioBase() { return 80000; }
    @Override public void aceptar(VisitorVuelo v) { v.visitar(this); }
}

class VueloFactory {
    public static Vuelo crear(String tipo, String codigo, int pasajeros, String temporada) {
        return switch (tipo.toLowerCase()) {
            case "nacional"      -> new Nacional(codigo, pasajeros, temporada);
            case "internacional" -> new Internacional(codigo, pasajeros, temporada);
            case "carga"         -> new Carga(codigo, pasajeros, temporada);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class OcupacionVisitor implements VisitorVuelo {
    private int totalPax = 0;
    private int nacionales = 0, internacionales = 0, carga = 0;
    @Override public void visitar(Nacional n)      { totalPax += n.getPasajeros(); nacionales++; }
    @Override public void visitar(Internacional i) { totalPax += i.getPasajeros(); internacionales++; }
    @Override public void visitar(Carga c)         { totalPax += c.getPasajeros(); carga++; }
    public int getTotalPax() { return totalPax; }
    public String conteo() { return "Nacionales: " + nacionales + ", Internacionales: " + internacionales + ", Carga: " + carga; }
}

interface EstrategiaTarifa {
    double precio(double base);
}

class TarifaAlta implements EstrategiaTarifa { @Override public double precio(double base) { return base * 1.3; } }
class TarifaBaja implements EstrategiaTarifa { @Override public double precio(double base) { return base; } }

class SelectorTarifa {
    public static EstrategiaTarifa seleccionar(String temporada) {
        return switch (temporada.toLowerCase()) {
            case "alta" -> new TarifaAlta();
            default     -> new TarifaBaja();
        };
    }
}
