/*
 * Nivel 9 — Ejercicio 72: PLANTILLA MÍNIMA Prueba 2 (memoriza este esqueleto)
 *
 * El sistema por capas más corto que combina lo esencial: interfaz ISistema +
 * Factory + Visitor + lectura de archivo. En la prueba, rellena el dominio del
 * enunciado sobre ESTE esqueleto. Ver `aprendizaje/plantilla-prueba2.md`.
 *
 * Lee data/items.txt ("tipo;nombre;valor").
 *
 * SALIDA ESPERADA:
 *   === Items ===
 *   A Uno (10)
 *   B Dos (20)
 *   A Tres (30)
 *   Total: 60
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio72_Plantilla_Minima.java && java Ejercicio72_Plantilla_Minima
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio72_Plantilla_Minima {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/items.txt";
        ISistemaItem sistema = new SistemaItemImpl();   // contra la interfaz
        cargar(sistema, ruta);
        System.out.print(sistema.reporte());
        System.out.println("Total: " + sistema.total());
    }

    private static void cargar(ISistemaItem sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            sistema.agregar(ItemFactory.crear(p[0], p[1], Integer.parseInt(p[2])));
        }
        sc.close();
    }
}

// ---------- contrato ----------
interface ISistemaItem {
    void agregar(Item x);
    int total();
    String reporte();
}

// ---------- modelo ----------
abstract class Item {
    protected String nombre;
    protected int valor;
    protected Item(String nombre, int valor) { this.nombre = nombre; this.valor = valor; }
    public int getValor() { return valor; }
    public abstract String tipo();
    public abstract void aceptar(VisitorItem v);
    @Override public String toString() { return tipo() + " " + nombre + " (" + valor + ")"; }
}

class ItemA extends Item {
    public ItemA(String nombre, int valor) { super(nombre, valor); }
    @Override public String tipo() { return "A"; }
    @Override public void aceptar(VisitorItem v) { v.visitar(this); }
}

class ItemB extends Item {
    public ItemB(String nombre, int valor) { super(nombre, valor); }
    @Override public String tipo() { return "B"; }
    @Override public void aceptar(VisitorItem v) { v.visitar(this); }
}

// ---------- factory ----------
class ItemFactory {
    public static Item crear(String tipo, String nombre, int valor) {
        return switch (tipo.toLowerCase()) {
            case "a" -> new ItemA(nombre, valor);
            case "b" -> new ItemB(nombre, valor);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

// ---------- visitor ----------
interface VisitorItem {
    void visitar(ItemA a);
    void visitar(ItemB b);
}

class SumaVisitor implements VisitorItem {
    private int total = 0;
    @Override public void visitar(ItemA a) { total += a.getValor(); }
    @Override public void visitar(ItemB b) { total += b.getValor(); }
    public int getTotal() { return total; }
}

// ---------- sistema ----------
class SistemaItemImpl implements ISistemaItem {
    private Item[] items = new Item[100];
    private int n = 0;

    @Override public void agregar(Item x) {
        if (n < items.length) { items[n] = x; n++; }
    }

    private void aplicar(VisitorItem v) {        // recorrido extraido (sin loop anidado)
        for (int i = 0; i < n; i++) items[i].aceptar(v);
    }

    @Override public int total() {
        SumaVisitor v = new SumaVisitor();
        aplicar(v);
        return v.getTotal();
    }

    @Override public String reporte() {
        String r = "=== Items ===\n";
        for (int i = 0; i < n; i++) r += items[i] + "\n";
        return r;
    }
}
