// Solución de referencia — mock-prueba1 (Refugio, P1 con menú). Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolRefugio {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "animales.txt";
        Refugio refugio = new Refugio();
        cargar(refugio, ruta);
        menu(refugio);
    }

    private static void cargar(Refugio r, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            r.agregar(crearAnimal(l));
        }
        sc.close();
    }

    private static Animal crearAnimal(String linea) {
        String[] p = linea.split(";");
        return switch (p[0].toLowerCase()) {
            case "perro"  -> new Perro(p[1], Integer.parseInt(p[2]));
            case "gato"   -> new Gato(p[1], Integer.parseInt(p[2]));
            case "conejo" -> new Conejo(p[1], Integer.parseInt(p[2]));
            default -> throw new IllegalArgumentException("Tipo no valido: " + p[0]);
        };
    }

    private static void menu(Refugio refugio) {
        Scanner sc = new Scanner(System.in);
        boolean correr = true;
        while (correr && sc.hasNextLine()) {
            mostrarMenu();
            String op = sc.nextLine().trim();
            switch (op) {
                case "1" -> System.out.print(refugio.listar());
                case "2" -> System.out.println("Costo mensual total: $" + refugio.costoTotal());
                case "3" -> contar(refugio, sc);
                case "4" -> agregar(refugio, sc);
                case "0" -> { System.out.println("Chao"); correr = false; }
                default  -> System.out.println("Opcion invalida");
            }
        }
    }

    private static void contar(Refugio refugio, Scanner sc) {
        if (!sc.hasNextLine()) return;
        String tipo = sc.nextLine().trim();
        System.out.println("Cantidad: " + refugio.contarPorTipo(tipo));
    }

    private static void agregar(Refugio refugio, Scanner sc) {
        if (!sc.hasNextLine()) return;
        refugio.agregar(crearAnimal(sc.nextLine().trim()));
        System.out.println("Agregado");
    }

    private static void mostrarMenu() {
        System.out.println("--- Refugio ---");
        System.out.println("1. Listar");
        System.out.println("2. Costo total");
        System.out.println("3. Contar por tipo");
        System.out.println("4. Agregar");
        System.out.println("0. Salir");
    }
}

abstract class Animal {
    protected String nombre;
    protected int edad;
    protected Animal(String nombre, int edad) { this.nombre = nombre; this.edad = edad; }
    public abstract String sonido();
    public abstract int costoMensual();
    public abstract String tipo();
    @Override public String toString() { return tipo() + " " + nombre + " (" + edad + ") - " + sonido(); }
}

class Perro extends Animal {
    public Perro(String n, int e) { super(n, e); }
    @Override public String sonido() { return "Guau"; }
    @Override public int costoMensual() { return 15000; }
    @Override public String tipo() { return "Perro"; }
}

class Gato extends Animal {
    public Gato(String n, int e) { super(n, e); }
    @Override public String sonido() { return "Miau"; }
    @Override public int costoMensual() { return 10000; }
    @Override public String tipo() { return "Gato"; }
}

class Conejo extends Animal {
    public Conejo(String n, int e) { super(n, e); }
    @Override public String sonido() { return "Toc"; }
    @Override public int costoMensual() { return 7000; }
    @Override public String tipo() { return "Conejo"; }
}

class Refugio {
    private Animal[] animales = new Animal[50];
    private int n = 0;

    public void agregar(Animal a) { if (n < animales.length) { animales[n] = a; n++; } }

    public int costoTotal() {
        int total = 0;
        for (int i = 0; i < n; i++) total += animales[i].costoMensual();
        return total;
    }

    public int contarPorTipo(String tipo) {
        int c = 0;
        for (int i = 0; i < n; i++) if (animales[i].tipo().equalsIgnoreCase(tipo)) c++;
        return c;
    }

    public String listar() {
        String r = "";
        for (int i = 0; i < n; i++) r += animales[i] + "\n";
        return r;
    }
}
