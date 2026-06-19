// Solución de referencia — mock-prueba2-restaurante. Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolRestaurante {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "pedido.txt";
        String servicio = "evento";
        ISistemaRestaurante sistema = new SistemaRestauranteImpl();
        cargar(sistema, ruta);

        double subtotal = sistema.subtotal();
        double propina = SelectorPropina.seleccionar(servicio).calcular(subtotal);

        System.out.print(sistema.reporte());
        System.out.println("Conteo -> " + sistema.conteo());
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Propina (" + servicio + "): $" + propina);
        System.out.println("Total: $" + (subtotal + propina));
    }

    private static void cargar(ISistemaRestaurante s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.agregar(PlatoFactory.crear(p[0], p[1], Double.parseDouble(p[2])));
        }
        sc.close();
    }
}

interface ISistemaRestaurante {
    void agregar(Plato p);
    double subtotal();
    String conteo();
    String reporte();
}

interface VisitorPlato {
    void visitar(Entrada e);
    void visitar(Fondo f);
    void visitar(Postre p);
}

abstract class Plato {
    protected String nombre;
    protected double precio;
    protected Plato(String nombre, double precio) { this.nombre = nombre; this.precio = precio; }
    public double getPrecio() { return precio; }
    public abstract String tipo();
    public abstract void aceptar(VisitorPlato v);
    @Override public String toString() { return tipo() + " " + nombre + " $" + precio; }
}

class Entrada extends Plato {
    public Entrada(String n, double p) { super(n, p); }
    @Override public String tipo() { return "Entrada"; }
    @Override public void aceptar(VisitorPlato v) { v.visitar(this); }
}

class Fondo extends Plato {
    public Fondo(String n, double p) { super(n, p); }
    @Override public String tipo() { return "Fondo"; }
    @Override public void aceptar(VisitorPlato v) { v.visitar(this); }
}

class Postre extends Plato {
    public Postre(String n, double p) { super(n, p); }
    @Override public String tipo() { return "Postre"; }
    @Override public void aceptar(VisitorPlato v) { v.visitar(this); }
}

class PlatoFactory {
    public static Plato crear(String tipo, String nombre, double precio) {
        return switch (tipo.toLowerCase()) {
            case "entrada" -> new Entrada(nombre, precio);
            case "fondo"   -> new Fondo(nombre, precio);
            case "postre"  -> new Postre(nombre, precio);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class CuentaVisitor implements VisitorPlato {
    private double subtotal = 0;
    private int entradas = 0, fondos = 0, postres = 0;
    @Override public void visitar(Entrada e) { subtotal += e.getPrecio(); entradas++; }
    @Override public void visitar(Fondo f)   { subtotal += f.getPrecio(); fondos++; }
    @Override public void visitar(Postre p)  { subtotal += p.getPrecio(); postres++; }
    public double getSubtotal() { return subtotal; }
    public String conteo() { return "Entradas: " + entradas + ", Fondos: " + fondos + ", Postres: " + postres; }
}

interface EstrategiaPropina {
    double calcular(double subtotal);
}

class PropinaLocal implements EstrategiaPropina { @Override public double calcular(double s) { return s * 0.10; } }
class PropinaDelivery implements EstrategiaPropina { @Override public double calcular(double s) { return 0; } }
class PropinaEvento implements EstrategiaPropina { @Override public double calcular(double s) { return s * 0.20; } }

class SelectorPropina {
    public static EstrategiaPropina seleccionar(String servicio) {
        return switch (servicio.toLowerCase()) {
            case "local"    -> new PropinaLocal();
            case "delivery" -> new PropinaDelivery();
            default         -> new PropinaEvento();
        };
    }
}

class SistemaRestauranteImpl implements ISistemaRestaurante {
    private Plato[] platos = new Plato[500];
    private int n = 0;

    @Override public void agregar(Plato p) { if (n < platos.length) { platos[n] = p; n++; } }

    private CuentaVisitor visitar() {
        CuentaVisitor v = new CuentaVisitor();
        for (int i = 0; i < n; i++) platos[i].aceptar(v);
        return v;
    }

    @Override public double subtotal() { return visitar().getSubtotal(); }
    @Override public String conteo() { return visitar().conteo(); }

    @Override public String reporte() {
        String r = "=== Pedido ===\n";
        for (int i = 0; i < n; i++) r += platos[i] + "\n";
        return r;
    }
}
