package logica;

import dominio.LibroFactory;
import dominio.CatalogoVisitor;
import dominio.ConteoVisitor;
import dominio.SistemaImpl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * TODA la I/O aqui. Carga libros.txt y luego ofrece un MENU (while+switch).
 * Guarda hasNextLine() para no romper si se acaba stdin (pruebas con pipe).
 */
public class App {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "libros.txt";
        ISistema sistema = new SistemaImpl();
        cargar(sistema, ruta);
        menu(sistema);
    }

    private static void cargar(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(LibroFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void menu(ISistema sistema) {
        Scanner sc = new Scanner(System.in);
        boolean correr = true;
        while (correr && sc.hasNextLine()) {
            mostrarMenu();
            String op = sc.nextLine().trim();
            switch (op) {
                case "1" -> catalogo(sistema);
                case "2" -> conteo(sistema);
                case "0" -> { System.out.println("Saliendo"); correr = false; }
                default  -> System.out.println("Opcion invalida");
            }
        }
    }

    private static void catalogo(ISistema sistema) {
        CatalogoVisitor v = new CatalogoVisitor();
        sistema.aplicar(v);
        System.out.print("=== Catalogo ===\n" + v.getTexto());
    }

    private static void conteo(ISistema sistema) {
        ConteoVisitor v = new ConteoVisitor();
        sistema.aplicar(v);
        System.out.println("Conteo -> " + v);
        System.out.println("Total copias: " + v.getTotalCopias());
    }

    private static void mostrarMenu() {
        System.out.println("--- BIBLIOTECA ---");
        System.out.println("1. Catalogo");
        System.out.println("2. Conteo + copias");
        System.out.println("0. Salir");
    }
}
