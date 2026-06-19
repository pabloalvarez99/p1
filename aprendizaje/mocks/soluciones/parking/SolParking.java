// Solución de referencia — mock-prueba2-parking. Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolParking {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "tickets.txt";
        ISistemaParking sistema = new SistemaParkingImpl();
        cargar(sistema, ruta);
        System.out.print(sistema.reporte());
        System.out.println("Conteo -> " + sistema.conteo());
        System.out.println("Recaudacion total: $" + sistema.recaudacion());
    }

    private static void cargar(ISistemaParking s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.agregar(TicketFactory.crear(p[0], p[1], Integer.parseInt(p[2])));
        }
        sc.close();
    }
}

interface ISistemaParking {
    void agregar(Ticket t);
    double recaudacion();
    String conteo();
    String reporte();
}

interface VisitorTicket {
    void visitar(Auto a);
    void visitar(Moto m);
    void visitar(Camion c);
}

abstract class Ticket {
    protected String patente;
    protected int horas;
    protected Ticket(String patente, int horas) { this.patente = patente; this.horas = horas; }
    public int getHoras() { return horas; }
    public abstract double tarifaHora();
    public abstract String tipo();
    public abstract void aceptar(VisitorTicket v);
    @Override public String toString() { return tipo() + " " + patente + " (" + horas + " h)"; }
}

class Auto extends Ticket {
    public Auto(String p, int h) { super(p, h); }
    @Override public double tarifaHora() { return 1500; }
    @Override public String tipo() { return "Auto"; }
    @Override public void aceptar(VisitorTicket v) { v.visitar(this); }
}

class Moto extends Ticket {
    public Moto(String p, int h) { super(p, h); }
    @Override public double tarifaHora() { return 800; }
    @Override public String tipo() { return "Moto"; }
    @Override public void aceptar(VisitorTicket v) { v.visitar(this); }
}

class Camion extends Ticket {
    public Camion(String p, int h) { super(p, h); }
    @Override public double tarifaHora() { return 3000; }
    @Override public String tipo() { return "Camion"; }
    @Override public void aceptar(VisitorTicket v) { v.visitar(this); }
}

class TicketFactory {
    public static Ticket crear(String tipo, String patente, int horas) {
        return switch (tipo.toLowerCase()) {
            case "auto"   -> new Auto(patente, horas);
            case "moto"   -> new Moto(patente, horas);
            case "camion" -> new Camion(patente, horas);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class RecaudacionVisitor implements VisitorTicket {
    private double total = 0;
    private int autos = 0, motos = 0, camiones = 0;
    @Override public void visitar(Auto a)   { total += a.tarifaHora() * a.getHoras(); autos++; }
    @Override public void visitar(Moto m)   { total += m.tarifaHora() * m.getHoras(); motos++; }
    @Override public void visitar(Camion c) { total += c.tarifaHora() * c.getHoras(); camiones++; }
    public double getTotal() { return total; }
    public String conteo() { return "Autos: " + autos + ", Motos: " + motos + ", Camiones: " + camiones; }
}

class SistemaParkingImpl implements ISistemaParking {
    private Ticket[] tickets = new Ticket[500];
    private int n = 0;

    @Override public void agregar(Ticket t) { if (n < tickets.length) { tickets[n] = t; n++; } }

    private RecaudacionVisitor visitar() {
        RecaudacionVisitor v = new RecaudacionVisitor();
        for (int i = 0; i < n; i++) tickets[i].aceptar(v);
        return v;
    }

    @Override public double recaudacion() { return visitar().getTotal(); }
    @Override public String conteo() { return visitar().conteo(); }

    @Override public String reporte() {
        String r = "=== Tickets ===\n";
        for (int i = 0; i < n; i++) r += tickets[i] + "\n";
        return r;
    }
}
