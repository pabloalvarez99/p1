/*
 * Nivel 8 — Ejercicio 57: Visitor (dos operaciones sobre jerarquia Figura)
 *
 * ENUNCIADO:
 *   Sobre una jerarquia de figuras, agregar SIN tocar las clases ni usar
 *   instanceof: (1) sumar el area total, (2) contar cuantas hay de cada tipo.
 *   Double dispatch: figura.aceptar(v) -> v.visitar(this).
 *   (Clases con sufijo V para no chocar con Ejercicio55 al hacer 'javac *.java'.)
 *
 * SALIDA ESPERADA:
 *   Area total: 33.71
 *   Circulos: 2, Rectangulos: 1, Triangulos: 1
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio57_Visitor_Figuras.java && java Ejercicio57_Visitor_Figuras
 */
public class Ejercicio57_Visitor_Figuras {
    public static void main(String[] args) {
        FiguraV[] figuras = {
            new CirculoV(2),
            new RectanguloV(3, 4),
            new TrianguloV(6, 2),
            new CirculoV(1)
        };

        SumaAreaVisitor area = new SumaAreaVisitor();
        aplicar(figuras, area);

        ContarPorTipoVisitor conteo = new ContarPorTipoVisitor();
        aplicar(figuras, conteo);

        System.out.println("Area total: " + r2(area.getTotal()));
        System.out.println(conteo);
    }

    private static void aplicar(FiguraV[] figuras, VisitorFigura v) {  // sin loop anidado
        for (FiguraV f : figuras) {
            f.aceptar(v);
        }
    }

    private static double r2(double x) {
        return Math.round(x * 100) / 100.0;
    }
}

interface VisitorFigura {
    void visitar(CirculoV c);
    void visitar(RectanguloV r);
    void visitar(TrianguloV t);
}

abstract class FiguraV {
    public abstract void aceptar(VisitorFigura v);
}

class CirculoV extends FiguraV {
    private double radio;
    public CirculoV(double radio) { this.radio = radio; }
    public double getRadio() { return radio; }
    @Override public void aceptar(VisitorFigura v) { v.visitar(this); }
}

class RectanguloV extends FiguraV {
    private double base, altura;
    public RectanguloV(double base, double altura) { this.base = base; this.altura = altura; }
    public double getBase() { return base; }
    public double getAltura() { return altura; }
    @Override public void aceptar(VisitorFigura v) { v.visitar(this); }
}

class TrianguloV extends FiguraV {
    private double base, altura;
    public TrianguloV(double base, double altura) { this.base = base; this.altura = altura; }
    public double getBase() { return base; }
    public double getAltura() { return altura; }
    @Override public void aceptar(VisitorFigura v) { v.visitar(this); }
}

class SumaAreaVisitor implements VisitorFigura {
    private double total = 0;
    @Override public void visitar(CirculoV c)    { total += Math.PI * c.getRadio() * c.getRadio(); }
    @Override public void visitar(RectanguloV r) { total += r.getBase() * r.getAltura(); }
    @Override public void visitar(TrianguloV t)  { total += t.getBase() * t.getAltura() / 2; }
    public double getTotal() { return total; }
}

class ContarPorTipoVisitor implements VisitorFigura {
    private int circulos = 0, rectangulos = 0, triangulos = 0;
    @Override public void visitar(CirculoV c)    { circulos++; }
    @Override public void visitar(RectanguloV r) { rectangulos++; }
    @Override public void visitar(TrianguloV t)  { triangulos++; }
    @Override public String toString() {
        return "Circulos: " + circulos + ", Rectangulos: " + rectangulos + ", Triangulos: " + triangulos;
    }
}
