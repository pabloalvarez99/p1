/*
 * Nivel 0 — Demo 5: Polimorfismo
 *
 * CONCEPTO: un arreglo del tipo padre guarda objetos de distintas subclases.
 *   Al llamar f.area(), Java ejecuta la versión de la subclase REAL ("cada uno
 *   sabe su área"). Cero instanceof, cero if por tipo.
 *
 * SALIDA ESPERADA:
 *   Circulo area=12.57
 *   Cuadrado area=9.0
 *   Circulo area=3.14
 *   Area total=24.71
 *
 * COMPILAR/CORRER:
 *   javac Demo5_Polimorfismo.java && java Demo5_Polimorfismo
 */
public class Demo5_Polimorfismo {
    public static void main(String[] args) {
        Figura[] figuras = { new Circulo(2), new Cuadrado(3), new Circulo(1) };
        double total = 0;
        for (Figura f : figuras) {
            System.out.println(f.nombre() + " area=" + r2(f.area()));  // versión de cada subclase
            total += f.area();
        }
        System.out.println("Area total=" + r2(total));
    }

    private static double r2(double x) {
        return Math.round(x * 100) / 100.0;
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

class Cuadrado extends Figura {
    private double lado;
    public Cuadrado(double lado) { this.lado = lado; }
    @Override public double area() { return lado * lado; }
    @Override public String nombre() { return "Cuadrado"; }
}
