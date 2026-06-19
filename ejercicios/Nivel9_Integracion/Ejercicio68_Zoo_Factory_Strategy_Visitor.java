/*
 * Nivel 9 — Ejercicio 68: Zoológico (Factory + Strategy + Visitor)
 *
 * ENUNCIADO:
 *   Leer data/zoo.txt ("especie;nombre;pesoKg"). Factory crea cada animal por
 *   especie. Un Visitor hace el censo (conteo por especie + peso total). Una
 *   Strategy calcula la racion diaria total segun la estacion (orthogonal al
 *   tipo): base = 5% del peso; verano x1.0, invierno x1.2.
 *
 * SALIDA ESPERADA (con data/zoo.txt incluido):
 *   === Censo ===
 *   Leones: 2, Pinguinos: 1, Serpientes: 1
 *   Peso total: 383.0 kg
 *   Racion diaria (invierno): 22.98 kg
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio68_Zoo_Factory_Strategy_Visitor.java && java Ejercicio68_Zoo_Factory_Strategy_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio68_Zoo_Factory_Strategy_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/zoo.txt";
        AnimalZoo[] animales = cargar(ruta);

        CensoVisitor censo = new CensoVisitor();
        aplicar(animales, censo);

        EstrategiaRacion plan = SelectorRacion.seleccionar("invierno");
        double racion = plan.calcular(censo.getPesoTotal());

        System.out.println("=== Censo ===");
        System.out.println(censo);
        System.out.println("Peso total: " + censo.getPesoTotal() + " kg");
        System.out.println("Racion diaria (invierno): " + r2(racion) + " kg");
    }

    private static AnimalZoo[] cargar(String ruta) throws FileNotFoundException {
        AnimalZoo[] a = new AnimalZoo[100];
        int n = 0;
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            a[n] = crear(linea);
            n++;
        }
        sc.close();
        return java.util.Arrays.copyOf(a, n);
    }

    private static AnimalZoo crear(String linea) {
        String[] p = linea.split(";");
        return AnimalZooFactory.crear(p[0], p[1], Double.parseDouble(p[2]));
    }

    private static void aplicar(AnimalZoo[] animales, VisitorZoo v) {
        for (AnimalZoo a : animales) {
            a.aceptar(v);
        }
    }

    private static double r2(double x) {
        return Math.round(x * 100) / 100.0;
    }
}

abstract class AnimalZoo {
    protected String nombre;
    protected double pesoKg;

    protected AnimalZoo(String nombre, double pesoKg) {
        this.nombre = nombre;
        this.pesoKg = pesoKg;
    }

    public double getPeso() { return pesoKg; }
    public abstract void aceptar(VisitorZoo v);
}

class Leon extends AnimalZoo {
    public Leon(String nombre, double peso) { super(nombre, peso); }
    @Override public void aceptar(VisitorZoo v) { v.visitar(this); }
}

class Pinguino extends AnimalZoo {
    public Pinguino(String nombre, double peso) { super(nombre, peso); }
    @Override public void aceptar(VisitorZoo v) { v.visitar(this); }
}

class Serpiente extends AnimalZoo {
    public Serpiente(String nombre, double peso) { super(nombre, peso); }
    @Override public void aceptar(VisitorZoo v) { v.visitar(this); }
}

class AnimalZooFactory {
    public static AnimalZoo crear(String especie, String nombre, double peso) {
        return switch (especie.toLowerCase()) {
            case "leon"      -> new Leon(nombre, peso);
            case "pinguino"  -> new Pinguino(nombre, peso);
            case "serpiente" -> new Serpiente(nombre, peso);
            default -> throw new IllegalArgumentException("Especie no valida: " + especie);
        };
    }
}

interface VisitorZoo {
    void visitar(Leon l);
    void visitar(Pinguino p);
    void visitar(Serpiente s);
}

class CensoVisitor implements VisitorZoo {
    private int leones = 0;
    private int pinguinos = 0;
    private int serpientes = 0;
    private double pesoTotal = 0;

    @Override public void visitar(Leon l)      { leones++;     pesoTotal += l.getPeso(); }
    @Override public void visitar(Pinguino p)  { pinguinos++;  pesoTotal += p.getPeso(); }
    @Override public void visitar(Serpiente s) { serpientes++; pesoTotal += s.getPeso(); }

    public double getPesoTotal() { return pesoTotal; }

    @Override
    public String toString() {
        return "Leones: " + leones + ", Pinguinos: " + pinguinos + ", Serpientes: " + serpientes;
    }
}

interface EstrategiaRacion {
    double calcular(double pesoTotal);
}

class RacionVerano implements EstrategiaRacion {
    @Override public double calcular(double pesoTotal) { return pesoTotal * 0.05; }
}

class RacionInvierno implements EstrategiaRacion {
    @Override public double calcular(double pesoTotal) { return pesoTotal * 0.05 * 1.2; }
}

class SelectorRacion {
    public static EstrategiaRacion seleccionar(String estacion) {
        return switch (estacion.toLowerCase()) {
            case "invierno" -> new RacionInvierno();
            default         -> new RacionVerano();
        };
    }
}
