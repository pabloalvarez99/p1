/*
 * Nivel 9 — Ejercicio 83: RRHH (TWIST: campo opcional con sentinel "-")
 *
 * ENUNCIADO:
 *   Leer data/empleados_rrhh.txt ("tipo;nombre;sueldo;bono"). El bono puede ser
 *   "-" (sin bono = 0). Factory crea Planta/Contrata. Visitor: nómina total
 *   (sueldo + bono) + conteo por tipo. El truco está en parsear el sentinel.
 *
 * SALIDA ESPERADA:
 *   === Empleados ===
 *   Planta Ana sueldo=1000 bono=200
 *   Contrata Beto sueldo=800 bono=0
 *   Planta Cata sueldo=1200 bono=0
 *   Contrata Dani sueldo=900 bono=100
 *   Conteo -> Planta: 2, Contrata: 2
 *   Nomina total: $4200
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio83_RRHH_Sentinel_Opcional.java && java Ejercicio83_RRHH_Sentinel_Opcional
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio83_RRHH_Sentinel_Opcional {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/empleados_rrhh.txt";
        Empleado[] empleados = cargar(ruta);

        NominaVisitor nomina = new NominaVisitor();
        aplicar(empleados, nomina);

        System.out.print(reporte(empleados));
        System.out.println("Conteo -> " + nomina.conteo());
        System.out.println("Nomina total: $" + nomina.getTotal());
    }

    private static Empleado[] cargar(String ruta) throws FileNotFoundException {
        Empleado[] arr = new Empleado[200];
        int n = 0;
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            int bono = p[3].equals("-") ? 0 : Integer.parseInt(p[3]);   // sentinel -> opcional
            arr[n] = EmpleadoFactory.crear(p[0], p[1], Integer.parseInt(p[2]), bono);
            n++;
        }
        sc.close();
        return java.util.Arrays.copyOf(arr, n);
    }

    private static void aplicar(Empleado[] empleados, VisitorEmpleado v) {
        for (Empleado e : empleados) e.aceptar(v);
    }

    private static String reporte(Empleado[] empleados) {
        String r = "=== Empleados ===\n";
        for (Empleado e : empleados) r += e + "\n";
        return r;
    }
}

interface VisitorEmpleado {
    void visitar(Planta p);
    void visitar(Contrata c);
}

abstract class Empleado {
    protected String nombre;
    protected int sueldo;
    protected int bono;
    protected Empleado(String nombre, int sueldo, int bono) {
        this.nombre = nombre; this.sueldo = sueldo; this.bono = bono;
    }
    public int total() { return sueldo + bono; }
    public abstract String tipo();
    public abstract void aceptar(VisitorEmpleado v);
    @Override public String toString() { return tipo() + " " + nombre + " sueldo=" + sueldo + " bono=" + bono; }
}

class Planta extends Empleado {
    public Planta(String n, int s, int b) { super(n, s, b); }
    @Override public String tipo() { return "Planta"; }
    @Override public void aceptar(VisitorEmpleado v) { v.visitar(this); }
}

class Contrata extends Empleado {
    public Contrata(String n, int s, int b) { super(n, s, b); }
    @Override public String tipo() { return "Contrata"; }
    @Override public void aceptar(VisitorEmpleado v) { v.visitar(this); }
}

class EmpleadoFactory {
    public static Empleado crear(String tipo, String nombre, int sueldo, int bono) {
        return switch (tipo.toLowerCase()) {
            case "planta"   -> new Planta(nombre, sueldo, bono);
            case "contrata" -> new Contrata(nombre, sueldo, bono);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class NominaVisitor implements VisitorEmpleado {
    private int total = 0;
    private int planta = 0, contrata = 0;
    @Override public void visitar(Planta p)   { total += p.total(); planta++; }
    @Override public void visitar(Contrata c) { total += c.total(); contrata++; }
    public int getTotal() { return total; }
    public String conteo() { return "Planta: " + planta + ", Contrata: " + contrata; }
}
