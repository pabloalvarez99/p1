/*
 * Nivel 9 — Ejercicio 74: Tienda (Factory + Strategy + Visitor) — 3 patrones
 *
 * ENUNCIADO:
 *   Leer data/productos.txt ("tipo;nombre;precio"). Factory crea Comida/Ropa/
 *   Electronica. Visitor: total sin descuento + conteo por tipo. Strategy:
 *   descuento por categoria (comida 5%, ropa 10%, electronica 15%) elegido por
 *   un selector; se aplica producto a producto para el total con descuento.
 *
 * SALIDA ESPERADA:
 *   === Tienda ===
 *   Comida Pan $1000.0
 *   Ropa Polera $15000.0
 *   Electronica Audifonos $30000.0
 *   Comida Leche $1200.0
 *   Conteo -> Comida: 2, Ropa: 1, Electronica: 1
 *   Total sin descuento: $47200.0
 *   Total con descuento: $41090.0
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio74_Tienda_Factory_Strategy_Visitor.java && java Ejercicio74_Tienda_Factory_Strategy_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio74_Tienda_Factory_Strategy_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/productos.txt";
        Producto[] productos = cargar(ruta);

        TotalVisitor total = new TotalVisitor();
        aplicar(productos, total);
        ConteoVisitor conteo = new ConteoVisitor();
        aplicar(productos, conteo);

        System.out.print(reporte(productos));
        System.out.println(conteo);
        System.out.println("Total sin descuento: $" + total.getTotal());
        System.out.println("Total con descuento: $" + totalConDescuento(productos));
    }

    private static Producto[] cargar(String ruta) throws FileNotFoundException {
        Producto[] arr = new Producto[200];
        int n = 0;
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            arr[n] = ProductoFactory.crear(p[0], p[1], Double.parseDouble(p[2]));
            n++;
        }
        sc.close();
        return java.util.Arrays.copyOf(arr, n);
    }

    private static void aplicar(Producto[] productos, VisitorProducto v) {
        for (Producto p : productos) p.aceptar(v);
    }

    private static String reporte(Producto[] productos) {
        String r = "=== Tienda ===\n";
        for (Producto p : productos) r += p + "\n";
        return r;
    }

    private static double totalConDescuento(Producto[] productos) {
        double t = 0;
        for (Producto p : productos) {
            t += SelectorDescuento.seleccionar(p.tipo()).aplicar(p.getPrecio());   // Strategy por categoria
        }
        return t;
    }
}

interface VisitorProducto {
    void visitar(Comida c);
    void visitar(Ropa r);
    void visitar(Electronica e);
}

abstract class Producto {
    protected String nombre;
    protected double precio;
    protected Producto(String nombre, double precio) { this.nombre = nombre; this.precio = precio; }
    public double getPrecio() { return precio; }
    public abstract String tipo();
    public abstract void aceptar(VisitorProducto v);
    @Override public String toString() { return tipo() + " " + nombre + " $" + precio; }
}

class Comida extends Producto {
    public Comida(String nombre, double precio) { super(nombre, precio); }
    @Override public String tipo() { return "Comida"; }
    @Override public void aceptar(VisitorProducto v) { v.visitar(this); }
}

class Ropa extends Producto {
    public Ropa(String nombre, double precio) { super(nombre, precio); }
    @Override public String tipo() { return "Ropa"; }
    @Override public void aceptar(VisitorProducto v) { v.visitar(this); }
}

class Electronica extends Producto {
    public Electronica(String nombre, double precio) { super(nombre, precio); }
    @Override public String tipo() { return "Electronica"; }
    @Override public void aceptar(VisitorProducto v) { v.visitar(this); }
}

class ProductoFactory {
    public static Producto crear(String tipo, String nombre, double precio) {
        return switch (tipo.toLowerCase()) {
            case "comida"      -> new Comida(nombre, precio);
            case "ropa"        -> new Ropa(nombre, precio);
            case "electronica" -> new Electronica(nombre, precio);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class TotalVisitor implements VisitorProducto {
    private double total = 0;
    @Override public void visitar(Comida c)      { total += c.getPrecio(); }
    @Override public void visitar(Ropa r)        { total += r.getPrecio(); }
    @Override public void visitar(Electronica e) { total += e.getPrecio(); }
    public double getTotal() { return total; }
}

class ConteoVisitor implements VisitorProducto {
    private int comida = 0, ropa = 0, electronica = 0;
    @Override public void visitar(Comida c)      { comida++; }
    @Override public void visitar(Ropa r)        { ropa++; }
    @Override public void visitar(Electronica e) { electronica++; }
    @Override public String toString() {
        return "Conteo -> Comida: " + comida + ", Ropa: " + ropa + ", Electronica: " + electronica;
    }
}

interface EstrategiaDescuento {
    double aplicar(double precio);
}

class DescuentoComida implements EstrategiaDescuento {
    @Override public double aplicar(double precio) { return precio * 0.95; }
}

class DescuentoRopa implements EstrategiaDescuento {
    @Override public double aplicar(double precio) { return precio * 0.90; }
}

class DescuentoElectronica implements EstrategiaDescuento {
    @Override public double aplicar(double precio) { return precio * 0.85; }
}

class SelectorDescuento {
    public static EstrategiaDescuento seleccionar(String categoria) {
        return switch (categoria.toLowerCase()) {
            case "ropa"        -> new DescuentoRopa();
            case "electronica" -> new DescuentoElectronica();
            default            -> new DescuentoComida();
        };
    }
}
