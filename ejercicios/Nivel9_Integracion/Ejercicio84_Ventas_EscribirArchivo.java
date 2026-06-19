/*
 * Nivel 9 — Ejercicio 84: Ventas (TWIST: escribir a archivo con BufferedWriter)
 *
 * ENUNCIADO:
 *   Leer data/ventas.txt ("vendedor;monto"). Acumular total y cantidad. Escribir
 *   un resumen a un archivo de salida con BufferedWriter, y luego leerlo de vuelta
 *   para mostrarlo (prueba de que se escribió).
 *
 * SALIDA ESPERADA (salida por defecto en data/salida.txt):
 *   Archivo generado: data/salida.txt
 *   --- Contenido ---
 *   Total ventas: $10000.0
 *   Ventas registradas: 3
 *
 * NOTA: salida.txt está en .gitignore (es generado, no se versiona).
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio84_Ventas_EscribirArchivo.java && java Ejercicio84_Ventas_EscribirArchivo
 */
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio84_Ventas_EscribirArchivo {
    public static void main(String[] args) throws IOException {
        String entrada = args.length > 0 ? args[0] : "data/ventas.txt";
        String salida  = args.length > 1 ? args[1] : "data/salida.txt";

        ISistemaVentas sistema = new SistemaVentasImpl();
        cargar(sistema, entrada);
        sistema.guardar(salida);

        System.out.println("Archivo generado: " + salida);
        System.out.println("--- Contenido ---");
        mostrar(salida);
    }

    private static void cargar(ISistemaVentas s, String ruta) throws IOException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.registrar(p[0], Double.parseDouble(p[1]));
        }
        sc.close();
    }

    private static void mostrar(String ruta) throws IOException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) System.out.println(sc.nextLine());
        sc.close();
    }
}

interface ISistemaVentas {
    void registrar(String vendedor, double monto);
    void guardar(String ruta) throws IOException;
}

class SistemaVentasImpl implements ISistemaVentas {
    private double total = 0;
    private int cantidad = 0;

    @Override public void registrar(String vendedor, double monto) {
        total += monto;
        cantidad++;
    }

    @Override public void guardar(String ruta) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));
        bw.write("Total ventas: $" + total);
        bw.newLine();
        bw.write("Ventas registradas: " + cantidad);
        bw.newLine();
        bw.close();
    }
}
