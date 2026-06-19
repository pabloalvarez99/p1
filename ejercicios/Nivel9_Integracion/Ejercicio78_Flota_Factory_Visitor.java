/*
 * Nivel 9 — Ejercicio 78: Flota de transporte (Factory + Visitor + ISistema)
 *
 * ENUNCIADO:
 *   Leer data/flota.txt ("tipo;patente;capacidad"). Factory crea Auto/Camion/Moto.
 *   Cada uno "sabe" su consumo por km (auto 0.08, camion 0.25, moto 0.04). Un
 *   Visitor calcula capacidad total + consumo promedio + conteo por tipo.
 *
 * SALIDA ESPERADA:
 *   === Flota ===
 *   Auto AA11 (cap 5)
 *   Camion BB22 (cap 20)
 *   Moto CC33 (cap 2)
 *   Auto DD44 (cap 5)
 *   Conteo -> Autos: 2, Camiones: 1, Motos: 1
 *   Capacidad total: 32
 *   Consumo promedio por km: 0.11
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio78_Flota_Factory_Visitor.java && java Ejercicio78_Flota_Factory_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio78_Flota_Factory_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/flota.txt";
        ISistemaFlota sistema = new SistemaFlotaImpl();
        cargar(sistema, ruta);
        System.out.print(sistema.reporte());
        System.out.println("Conteo -> " + sistema.conteo());
        System.out.println("Capacidad total: " + sistema.capacidadTotal());
        System.out.println("Consumo promedio por km: " + sistema.consumoPromedio());
    }

    private static void cargar(ISistemaFlota sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            sistema.agregar(VehiculoFactory.crear(p[0], p[1], Integer.parseInt(p[2])));
        }
        sc.close();
    }
}

interface ISistemaFlota {
    void agregar(Vehiculo v);
    int capacidadTotal();
    double consumoPromedio();
    String conteo();
    String reporte();
}

interface VisitorVehiculo {
    void visitar(Auto a);
    void visitar(Camion c);
    void visitar(Moto m);
}

abstract class Vehiculo {
    protected String patente;
    protected int capacidad;
    protected Vehiculo(String patente, int capacidad) { this.patente = patente; this.capacidad = capacidad; }
    public int getCapacidad() { return capacidad; }
    public abstract String tipo();
    public abstract double consumoPorKm();
    public abstract void aceptar(VisitorVehiculo v);
    @Override public String toString() { return tipo() + " " + patente + " (cap " + capacidad + ")"; }
}

class Auto extends Vehiculo {
    public Auto(String p, int c) { super(p, c); }
    @Override public String tipo() { return "Auto"; }
    @Override public double consumoPorKm() { return 0.08; }
    @Override public void aceptar(VisitorVehiculo v) { v.visitar(this); }
}

class Camion extends Vehiculo {
    public Camion(String p, int c) { super(p, c); }
    @Override public String tipo() { return "Camion"; }
    @Override public double consumoPorKm() { return 0.25; }
    @Override public void aceptar(VisitorVehiculo v) { v.visitar(this); }
}

class Moto extends Vehiculo {
    public Moto(String p, int c) { super(p, c); }
    @Override public String tipo() { return "Moto"; }
    @Override public double consumoPorKm() { return 0.04; }
    @Override public void aceptar(VisitorVehiculo v) { v.visitar(this); }
}

class VehiculoFactory {
    public static Vehiculo crear(String tipo, String patente, int capacidad) {
        return switch (tipo.toLowerCase()) {
            case "auto"   -> new Auto(patente, capacidad);
            case "camion" -> new Camion(patente, capacidad);
            case "moto"   -> new Moto(patente, capacidad);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class FlotaVisitor implements VisitorVehiculo {
    private int autos = 0, camiones = 0, motos = 0;
    private int capTotal = 0;
    private double consumoTotal = 0;
    private int n = 0;
    @Override public void visitar(Auto a)   { autos++;    acumular(a.getCapacidad(), a.consumoPorKm()); }
    @Override public void visitar(Camion c) { camiones++; acumular(c.getCapacidad(), c.consumoPorKm()); }
    @Override public void visitar(Moto m)   { motos++;    acumular(m.getCapacidad(), m.consumoPorKm()); }
    private void acumular(int cap, double consumo) { capTotal += cap; consumoTotal += consumo; n++; }
    public int getCapTotal() { return capTotal; }
    public double getConsumoPromedio() { return n == 0 ? 0 : Math.round((consumoTotal / n) * 100) / 100.0; }
    public String conteo() { return "Autos: " + autos + ", Camiones: " + camiones + ", Motos: " + motos; }
}

class SistemaFlotaImpl implements ISistemaFlota {
    private Vehiculo[] vehiculos = new Vehiculo[200];
    private int n = 0;

    @Override public void agregar(Vehiculo v) {
        if (n < vehiculos.length) { vehiculos[n] = v; n++; }
    }

    private FlotaVisitor visitar() {
        FlotaVisitor v = new FlotaVisitor();
        for (int i = 0; i < n; i++) vehiculos[i].aceptar(v);
        return v;
    }

    @Override public int capacidadTotal() { return visitar().getCapTotal(); }
    @Override public double consumoPromedio() { return visitar().getConsumoPromedio(); }
    @Override public String conteo() { return visitar().conteo(); }

    @Override public String reporte() {
        String r = "=== Flota ===\n";
        for (int i = 0; i < n; i++) r += vehiculos[i] + "\n";
        return r;
    }
}
