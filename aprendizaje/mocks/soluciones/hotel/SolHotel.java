// Solución de referencia — mock-prueba2-hotel (twist: validar solape). Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolHotel {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "reservas.txt";
        ISistemaHotel sistema = new SistemaHotelImpl();
        cargar(sistema, ruta);                       // los solapes se rechazan al agregar
        System.out.print(sistema.reporte());
        System.out.println("Conteo -> " + sistema.conteo());
        System.out.println("Ingreso total: $" + sistema.ingresoTotal());
    }

    private static void cargar(ISistemaHotel s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            Habitacion h = HabitacionFactory.crear(p[0], Integer.parseInt(p[1]));
            s.agregar(new Reserva(h, Integer.parseInt(p[2]), Integer.parseInt(p[3])));
        }
        sc.close();
    }
}

interface ISistemaHotel {
    void agregar(Reserva r);
    double ingresoTotal();
    String conteo();
    String reporte();
}

interface VisitorHab {
    void visitar(Simple s);
    void visitar(Doble d);
    void visitar(Suite s);
}

abstract class Habitacion {
    protected int numero;
    protected Habitacion(int numero) { this.numero = numero; }
    public int getNumero() { return numero; }
    public abstract double precioNoche();
    public abstract String tipo();
    public abstract void aceptar(VisitorHab v);
}

class Simple extends Habitacion {
    public Simple(int n) { super(n); }
    @Override public double precioNoche() { return 30000; }
    @Override public String tipo() { return "Simple"; }
    @Override public void aceptar(VisitorHab v) { v.visitar(this); }
}

class Doble extends Habitacion {
    public Doble(int n) { super(n); }
    @Override public double precioNoche() { return 50000; }
    @Override public String tipo() { return "Doble"; }
    @Override public void aceptar(VisitorHab v) { v.visitar(this); }
}

class Suite extends Habitacion {
    public Suite(int n) { super(n); }
    @Override public double precioNoche() { return 100000; }
    @Override public String tipo() { return "Suite"; }
    @Override public void aceptar(VisitorHab v) { v.visitar(this); }
}

class HabitacionFactory {
    public static Habitacion crear(String tipo, int numero) {
        return switch (tipo.toLowerCase()) {
            case "simple" -> new Simple(numero);
            case "doble"  -> new Doble(numero);
            case "suite"  -> new Suite(numero);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class Reserva {
    private Habitacion habitacion;
    private int diaInicio, diaFin;
    public Reserva(Habitacion h, int diaInicio, int diaFin) {
        this.habitacion = h; this.diaInicio = diaInicio; this.diaFin = diaFin;
    }
    public Habitacion getHabitacion() { return habitacion; }
    public int getInicio() { return diaInicio; }
    public int getFin() { return diaFin; }
    public int noches() { return diaFin - diaInicio; }
    @Override public String toString() {
        return habitacion.tipo() + " " + habitacion.getNumero() + " [" + diaInicio + "-" + diaFin + "]";
    }
}

class ConteoVisitor implements VisitorHab {
    private int simple = 0, doble = 0, suite = 0;
    @Override public void visitar(Simple s) { simple++; }
    @Override public void visitar(Doble d)  { doble++; }
    @Override public void visitar(Suite s)  { suite++; }
    @Override public String toString() { return "Simple: " + simple + ", Doble: " + doble + ", Suite: " + suite; }
}

class SistemaHotelImpl implements ISistemaHotel {
    private Reserva[] reservas = new Reserva[500];
    private int n = 0;

    @Override public void agregar(Reserva r) {
        if (seSolapa(r.getHabitacion().getNumero(), r.getInicio(), r.getFin())) {
            System.out.println("Reserva rechazada (solapa): " + r.getHabitacion().getNumero()
                    + " [" + r.getInicio() + "-" + r.getFin() + "]");
            return;
        }
        if (n < reservas.length) { reservas[n] = r; n++; }
    }

    private boolean seSolapa(int numero, int ini, int fin) {     // método extraído -> sin loop anidado
        for (int i = 0; i < n; i++) {
            Reserva o = reservas[i];
            if (o.getHabitacion().getNumero() == numero && ini < o.getFin() && o.getInicio() < fin) return true;
        }
        return false;
    }

    @Override public double ingresoTotal() {
        double total = 0;
        for (int i = 0; i < n; i++) total += reservas[i].getHabitacion().precioNoche() * reservas[i].noches();
        return total;
    }

    @Override public String conteo() {
        ConteoVisitor v = new ConteoVisitor();
        for (int i = 0; i < n; i++) reservas[i].getHabitacion().aceptar(v);
        return v.toString();
    }

    @Override public String reporte() {
        String r = "=== Reservas ===\n";
        for (int i = 0; i < n; i++) r += reservas[i] + "\n";
        return r;
    }
}
