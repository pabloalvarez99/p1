/*
 * Nivel 9 — Ejercicio 75: Inventario con MENÚ (Factory + Visitor + ISistema + CLI)
 *
 * ENUNCIADO:
 *   Sistema completo estilo Prueba 2 CON menú: carga inicial desde archivo, luego
 *   while+switch. Factory crea Perecible/Duradero. Visitor calcula el valor total.
 *   Opción 3 lee otra línea "tipo;nombre;valor" y la agrega vía Factory.
 *   GUARDA hasNextLine() para no lanzar NoSuchElementException al acabar stdin.
 *
 * SALIDA ESPERADA (entrada: 1, 2, 0):
 *   --- MENU ---
 *   1. Listar
 *   2. Valor total
 *   3. Agregar (tipo;nombre;valor)
 *   0. Salir
 *   === Inventario ===
 *   Perecible Leche (800)
 *   Duradero Sarten (12000)
 *   --- MENU ---
 *   1. Listar
 *   2. Valor total
 *   3. Agregar (tipo;nombre;valor)
 *   0. Salir
 *   Valor total: $12800
 *   --- MENU ---
 *   1. Listar
 *   2. Valor total
 *   3. Agregar (tipo;nombre;valor)
 *   0. Salir
 *   Saliendo
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio75_Inventario_Menu.java && java Ejercicio75_Inventario_Menu
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio75_Inventario_Menu {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/inventario.txt";
        ISistemaInventario sistema = new SistemaInventarioImpl();
        cargar(sistema, ruta);
        menu(sistema);
    }

    private static void cargar(ISistemaInventario sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            sistema.agregar(crear(linea));
        }
        sc.close();
    }

    private static Articulo crear(String linea) {
        String[] p = linea.split(";");
        return ArticuloFactory.crear(p[0], p[1], Integer.parseInt(p[2]));
    }

    private static void menu(ISistemaInventario sistema) {
        Scanner sc = new Scanner(System.in);
        boolean correr = true;
        while (correr && sc.hasNextLine()) {       // guarda: no romper si se acaba stdin
            mostrarMenu();
            String op = sc.nextLine().trim();
            switch (op) {
                case "1" -> System.out.print(sistema.reporte());
                case "2" -> System.out.println("Valor total: $" + sistema.valorTotal());
                case "3" -> agregarDesdeConsola(sistema, sc);
                case "0" -> { System.out.println("Saliendo"); correr = false; }
                default  -> System.out.println("Opcion invalida");
            }
        }
    }

    private static void agregarDesdeConsola(ISistemaInventario sistema, Scanner sc) {
        if (!sc.hasNextLine()) return;
        sistema.agregar(crear(sc.nextLine().trim()));
        System.out.println("Agregado");
    }

    private static void mostrarMenu() {
        System.out.println("--- MENU ---");
        System.out.println("1. Listar");
        System.out.println("2. Valor total");
        System.out.println("3. Agregar (tipo;nombre;valor)");
        System.out.println("0. Salir");
    }
}

interface ISistemaInventario {
    void agregar(Articulo a);
    int valorTotal();
    String reporte();
}

abstract class Articulo {
    protected String nombre;
    protected int valor;
    protected Articulo(String nombre, int valor) { this.nombre = nombre; this.valor = valor; }
    public int getValor() { return valor; }
    public abstract String tipo();
    public abstract void aceptar(VisitorArticulo v);
    @Override public String toString() { return tipo() + " " + nombre + " (" + valor + ")"; }
}

class Perecible extends Articulo {
    public Perecible(String nombre, int valor) { super(nombre, valor); }
    @Override public String tipo() { return "Perecible"; }
    @Override public void aceptar(VisitorArticulo v) { v.visitar(this); }
}

class Duradero extends Articulo {
    public Duradero(String nombre, int valor) { super(nombre, valor); }
    @Override public String tipo() { return "Duradero"; }
    @Override public void aceptar(VisitorArticulo v) { v.visitar(this); }
}

class ArticuloFactory {
    public static Articulo crear(String tipo, String nombre, int valor) {
        return switch (tipo.toLowerCase()) {
            case "perecible" -> new Perecible(nombre, valor);
            case "duradero"  -> new Duradero(nombre, valor);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

interface VisitorArticulo {
    void visitar(Perecible p);
    void visitar(Duradero d);
}

class ValorVisitor implements VisitorArticulo {
    private int total = 0;
    @Override public void visitar(Perecible p) { total += p.getValor(); }
    @Override public void visitar(Duradero d)  { total += d.getValor(); }
    public int getTotal() { return total; }
}

class SistemaInventarioImpl implements ISistemaInventario {
    private Articulo[] articulos = new Articulo[200];
    private int n = 0;

    @Override public void agregar(Articulo a) {
        if (n < articulos.length) { articulos[n] = a; n++; }
    }

    private void aplicar(VisitorArticulo v) {
        for (int i = 0; i < n; i++) articulos[i].aceptar(v);
    }

    @Override public int valorTotal() {
        ValorVisitor v = new ValorVisitor();
        aplicar(v);
        return v.getTotal();
    }

    @Override public String reporte() {
        String r = "=== Inventario ===\n";
        for (int i = 0; i < n; i++) r += articulos[i] + "\n";
        return r;
    }
}
