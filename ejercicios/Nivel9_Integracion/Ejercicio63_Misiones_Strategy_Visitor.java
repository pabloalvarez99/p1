/*
 * Nivel 9 — Ejercicio 63: Misiones (Factory + Strategy + Visitor)
 *
 * ENUNCIADO:
 *   Leer data/misiones.txt ("tipo;nombre;duracion;presupuesto;nivel"). Crear
 *   cada mision con MisionFactory. Para cada una, EstrategiaSelector elige la
 *   estrategia de planificacion (Strategy) segun reglas y la aplica. Luego un
 *   EstadisticasVisitor cuenta por tipo y suma presupuesto (Visitor).
 *
 *   Reglas selector: nivel ALTO -> Riesgo; si presupuesto>50000 -> Recursos;
 *                    si duracion<100 -> Tiempo; si no -> Recursos (default).
 *
 * SALIDA ESPERADA (con el data/misiones.txt incluido):
 *   === Planificacion ===
 *   [Riesgo] Mision Marte evaluada por peligro.
 *   [Recursos] Mision Europa optimiza recursos.
 *   [Recursos] Mision Luna optimiza recursos.
 *   === Estadisticas ===
 *   Exploracion: 1, Investigacion: 1, Colonizacion: 1
 *   Presupuesto total: $130000.0
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio63_Misiones_Strategy_Visitor.java && java Ejercicio63_Misiones_Strategy_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio63_Misiones_Strategy_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/misiones.txt";
        Mision[] misiones = cargar(ruta);

        System.out.println("=== Planificacion ===");
        planificarTodas(misiones);

        EstadisticasVisitor stats = new EstadisticasVisitor();
        aplicar(misiones, stats);
        System.out.println("=== Estadisticas ===");
        System.out.println(stats);
        System.out.println("Presupuesto total: $" + stats.getPresupuestoTotal());
    }

    private static Mision[] cargar(String ruta) throws FileNotFoundException {
        Mision[] m = new Mision[100];
        int n = 0;
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            m[n] = crear(linea);
            n++;
        }
        sc.close();
        return java.util.Arrays.copyOf(m, n);
    }

    private static Mision crear(String linea) {
        String[] p = linea.split(";");
        return MisionFactory.crear(p[0], p[1], Integer.parseInt(p[2]), Double.parseDouble(p[3]), p[4]);
    }

    private static void planificarTodas(Mision[] misiones) {
        for (Mision m : misiones) {
            EstrategiaPlanificacion e = EstrategiaSelector.seleccionar(m.getDuracion(), m.getPresupuesto(), m.getNivel());
            e.planificar(m);
        }
    }

    private static void aplicar(Mision[] misiones, VisitorMision v) {
        for (Mision m : misiones) {
            m.aceptar(v);
        }
    }
}

abstract class Mision {
    protected String nombre;
    protected int duracion;
    protected double presupuesto;
    protected String nivel;

    protected Mision(String nombre, int duracion, double presupuesto, String nivel) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.presupuesto = presupuesto;
        this.nivel = nivel;
    }

    public String getNombre() { return nombre; }
    public int getDuracion() { return duracion; }
    public double getPresupuesto() { return presupuesto; }
    public String getNivel() { return nivel; }
    public abstract void aceptar(VisitorMision v);
}

class Exploracion extends Mision {
    public Exploracion(String n, int d, double p, String nv) { super(n, d, p, nv); }
    @Override public void aceptar(VisitorMision v) { v.visitar(this); }
}

class Investigacion extends Mision {
    public Investigacion(String n, int d, double p, String nv) { super(n, d, p, nv); }
    @Override public void aceptar(VisitorMision v) { v.visitar(this); }
}

class Colonizacion extends Mision {
    public Colonizacion(String n, int d, double p, String nv) { super(n, d, p, nv); }
    @Override public void aceptar(VisitorMision v) { v.visitar(this); }
}

class MisionFactory {
    public static Mision crear(String tipo, String nombre, int duracion, double presupuesto, String nivel) {
        return switch (tipo.toLowerCase()) {
            case "exploracion"   -> new Exploracion(nombre, duracion, presupuesto, nivel);
            case "investigacion" -> new Investigacion(nombre, duracion, presupuesto, nivel);
            case "colonizacion"  -> new Colonizacion(nombre, duracion, presupuesto, nivel);
            default -> throw new IllegalArgumentException("Tipo de mision no valido: " + tipo);
        };
    }
}

interface EstrategiaPlanificacion {
    void planificar(Mision m);
}

class EstrategiaPorRiesgo implements EstrategiaPlanificacion {
    @Override public void planificar(Mision m) {
        System.out.println("[Riesgo] Mision " + m.getNombre() + " evaluada por peligro.");
    }
}

class EstrategiaPorRecursos implements EstrategiaPlanificacion {
    @Override public void planificar(Mision m) {
        System.out.println("[Recursos] Mision " + m.getNombre() + " optimiza recursos.");
    }
}

class EstrategiaPorTiempo implements EstrategiaPlanificacion {
    @Override public void planificar(Mision m) {
        System.out.println("[Tiempo] Mision " + m.getNombre() + " prioriza cronograma.");
    }
}

class EstrategiaSelector {
    public static EstrategiaPlanificacion seleccionar(int duracion, double presupuesto, String nivel) {
        if (nivel.equalsIgnoreCase("ALTO")) return new EstrategiaPorRiesgo();
        if (presupuesto > 50000) return new EstrategiaPorRecursos();
        if (duracion < 100) return new EstrategiaPorTiempo();
        return new EstrategiaPorRecursos();   // por defecto
    }
}

interface VisitorMision {
    void visitar(Exploracion e);
    void visitar(Investigacion i);
    void visitar(Colonizacion c);
}

class EstadisticasVisitor implements VisitorMision {
    private int exploracion = 0;
    private int investigacion = 0;
    private int colonizacion = 0;
    private double presupuestoTotal = 0;

    @Override public void visitar(Exploracion e)   { exploracion++;   presupuestoTotal += e.getPresupuesto(); }
    @Override public void visitar(Investigacion i) { investigacion++; presupuestoTotal += i.getPresupuesto(); }
    @Override public void visitar(Colonizacion c)  { colonizacion++;  presupuestoTotal += c.getPresupuesto(); }

    public double getPresupuestoTotal() { return presupuestoTotal; }

    @Override
    public String toString() {
        return "Exploracion: " + exploracion + ", Investigacion: " + investigacion + ", Colonizacion: " + colonizacion;
    }
}
