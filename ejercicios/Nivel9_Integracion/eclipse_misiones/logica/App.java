package logica;

import dominio.MisionFactory;
import dominio.SistemaImpl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "misiones.txt";
        ISistema sistema = new SistemaImpl();
        cargar(sistema, ruta);

        System.out.println("=== Planificacion ===");
        sistema.planificarTodas();
        System.out.println("=== Estadisticas ===");
        System.out.println(sistema.estadisticas());
        System.out.println("Presupuesto total: $" + sistema.presupuestoTotal());
    }

    private static void cargar(ISistema sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            sistema.agregar(MisionFactory.crear(p[0], p[1], Integer.parseInt(p[2]), Double.parseDouble(p[3]), p[4]));
        }
        sc.close();
    }
}
