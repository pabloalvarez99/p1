/*
 * Nivel 8 — Ejercicio 55: Factory + polimorfismo (figuras y area)
 *
 * ENUNCIADO:
 *   FiguraFactory.crear(spec) construye Circulo/Rectangulo/Triangulo desde un
 *   String "tipo;dim1[;dim2]". Cada figura calcula su propia area (polimorfismo).
 *   Imprimir nombre + area (2 decimales, separador '.' independiente de locale).
 *
 * SALIDA ESPERADA:
 *   Circulo area=28.27
 *   Rectangulo area=20.0
 *   Triangulo area=24.0
 *
 * NOTA: se evita printf("%f") porque su separador decimal depende del locale.
 *       r2() redondea a 2 decimales y el toString de double usa siempre '.'.
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio55_Factory_Figuras.java && java Ejercicio55_Factory_Figuras
 */
public class Ejercicio55_Factory_Figuras {
    public static void main(String[] args) {
        String[] specs = { "circulo;3", "rectangulo;4;5", "triangulo;6;8" };
        Figura[] figuras = new Figura[specs.length];
        int n = 0;
        for (String spec : specs) {
            figuras[n] = crearDesdeSpec(spec);   // metodo extraido -> sin loop anidado
            n++;
        }
        for (Figura f : figuras) {
            System.out.println(f.nombre() + " area=" + r2(f.area()));
        }
    }

    private static Figura crearDesdeSpec(String spec) {
        return FiguraFactory.crear(spec.split(";"));
    }

    private static double r2(double x) {
        return Math.round(x * 100) / 100.0;
    }
}

class FiguraFactory {
    public static Figura crear(String[] p) {
        return switch (p[0].toLowerCase()) {
            case "circulo"    -> new Circulo(Double.parseDouble(p[1]));
            case "rectangulo" -> new Rectangulo(Double.parseDouble(p[1]), Double.parseDouble(p[2]));
            case "triangulo"  -> new Triangulo(Double.parseDouble(p[1]), Double.parseDouble(p[2]));
            default -> throw new IllegalArgumentException("Figura no valida: " + p[0]);
        };
    }
}

abstract class Figura {
    public abstract double area();
    public abstract String nombre();
}

class Circulo extends Figura {
    private double radio;
    public Circulo(double radio) { this.radio = radio; }
    @Override public double area() { return Math.PI * radio * radio; }
    @Override public String nombre() { return "Circulo"; }
}

class Rectangulo extends Figura {
    private double base, altura;
    public Rectangulo(double base, double altura) { this.base = base; this.altura = altura; }
    @Override public double area() { return base * altura; }
    @Override public String nombre() { return "Rectangulo"; }
}

class Triangulo extends Figura {
    private double base, altura;
    public Triangulo(double base, double altura) { this.base = base; this.altura = altura; }
    @Override public double area() { return base * altura / 2; }
    @Override public String nombre() { return "Triangulo"; }
}
