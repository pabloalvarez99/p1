/*
 * Nivel 9 — Ejercicio 73: Universidad (Factory + Visitor + ISistema)
 *
 * ENUNCIADO:
 *   Leer data/alumnos.txt ("tipo;nombre;nota"). Factory crea Pregrado/Postgrado/
 *   Intercambio. Un Visitor arma el reporte con estado (nota>=4.0 APROBADO) y
 *   otro calcula el promedio general. Capa ISistemaUniversidad/Impl.
 *   (Variante de 2 patrones: Factory + Visitor, como el banco.)
 *
 * SALIDA ESPERADA:
 *   === Alumnos ===
 *   Pregrado Ana 5.5 APROBADO
 *   Postgrado Beto 6.2 APROBADO
 *   Intercambio Cata 4.8 APROBADO
 *   Pregrado Dani 3.5 REPROBADO
 *   Promedio general: 5.0
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio73_Universidad_Factory_Visitor.java && java Ejercicio73_Universidad_Factory_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio73_Universidad_Factory_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/alumnos.txt";
        ISistemaUniversidad sistema = new SistemaUniversidadImpl();
        cargar(sistema, ruta);
        System.out.print(sistema.reporte());
        System.out.println("Promedio general: " + sistema.promedio());
    }

    private static void cargar(ISistemaUniversidad sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            sistema.agregar(AlumnoFactory.crear(p[0], p[1], Double.parseDouble(p[2])));
        }
        sc.close();
    }
}

interface ISistemaUniversidad {
    void agregar(Alumno a);
    double promedio();
    String reporte();
}

abstract class Alumno {
    protected String nombre;
    protected double nota;
    protected Alumno(String nombre, double nota) { this.nombre = nombre; this.nota = nota; }
    public String getNombre() { return nombre; }
    public double getNota() { return nota; }
    public abstract String tipo();
    public abstract void aceptar(VisitorAlumno v);
}

class Pregrado extends Alumno {
    public Pregrado(String nombre, double nota) { super(nombre, nota); }
    @Override public String tipo() { return "Pregrado"; }
    @Override public void aceptar(VisitorAlumno v) { v.visitar(this); }
}

class Postgrado extends Alumno {
    public Postgrado(String nombre, double nota) { super(nombre, nota); }
    @Override public String tipo() { return "Postgrado"; }
    @Override public void aceptar(VisitorAlumno v) { v.visitar(this); }
}

class Intercambio extends Alumno {
    public Intercambio(String nombre, double nota) { super(nombre, nota); }
    @Override public String tipo() { return "Intercambio"; }
    @Override public void aceptar(VisitorAlumno v) { v.visitar(this); }
}

class AlumnoFactory {
    public static Alumno crear(String tipo, String nombre, double nota) {
        return switch (tipo.toLowerCase()) {
            case "pregrado"    -> new Pregrado(nombre, nota);
            case "postgrado"   -> new Postgrado(nombre, nota);
            case "intercambio" -> new Intercambio(nombre, nota);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

interface VisitorAlumno {
    void visitar(Pregrado p);
    void visitar(Postgrado p);
    void visitar(Intercambio i);
}

class ReporteVisitor implements VisitorAlumno {
    private String texto = "";
    @Override public void visitar(Pregrado p)    { linea(p); }
    @Override public void visitar(Postgrado p)   { linea(p); }
    @Override public void visitar(Intercambio i) { linea(i); }
    private void linea(Alumno a) {
        texto += a.tipo() + " " + a.getNombre() + " " + a.getNota() + " " + estado(a.getNota()) + "\n";
    }
    private String estado(double nota) { return nota >= 4.0 ? "APROBADO" : "REPROBADO"; }
    public String getTexto() { return texto; }
}

class PromedioVisitor implements VisitorAlumno {
    private double suma = 0;
    private int n = 0;
    @Override public void visitar(Pregrado p)    { acumular(p.getNota()); }
    @Override public void visitar(Postgrado p)   { acumular(p.getNota()); }
    @Override public void visitar(Intercambio i) { acumular(i.getNota()); }
    private void acumular(double nota) { suma += nota; n++; }
    public double getPromedio() { return n == 0 ? 0 : Math.round((suma / n) * 100) / 100.0; }
}

class SistemaUniversidadImpl implements ISistemaUniversidad {
    private Alumno[] alumnos = new Alumno[200];
    private int n = 0;

    @Override public void agregar(Alumno a) {
        if (n < alumnos.length) { alumnos[n] = a; n++; }
    }

    private void aplicar(VisitorAlumno v) {
        for (int i = 0; i < n; i++) alumnos[i].aceptar(v);
    }

    @Override public double promedio() {
        PromedioVisitor v = new PromedioVisitor();
        aplicar(v);
        return v.getPromedio();
    }

    @Override public String reporte() {
        ReporteVisitor v = new ReporteVisitor();
        aplicar(v);
        return "=== Alumnos ===\n" + v.getTexto();
    }
}
