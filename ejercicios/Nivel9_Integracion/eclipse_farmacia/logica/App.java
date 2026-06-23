package logica;

import dominio.SistemaFactory;
import dominio.Medicamento;
import dominio.MedicamentoFactory;
import dominio.IngresoVisitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** TODA la I/O aqui. Reporte AGRUPADO por tipo (subtotales) estilo Property Boss. */
public class App {
    public static void main(String[] args) throws FileNotFoundException {
        procesar(0, "NORMAL");
        System.out.println();
        procesar(1, "MAYORISTA");
    }

    private static void procesar(int tipo, String titulo) throws FileNotFoundException {
        ISistema s = SistemaFactory.getSistema(tipo);
        cargarMedicamentos(s, "medicamentos.txt");
        cargarVentas(s, "ventas.txt");
        s.aplicarPolitica();

        IngresoVisitor v = new IngresoVisitor();
        s.aplicar(v);

        System.out.println(titulo);
        System.out.println("Ingresos por tipo");
        System.out.println("  Genericos: $" + v.getGenericos());
        System.out.println("  Marca: $" + v.getMarca());
        System.out.println("  Controlados: $" + v.getControlados());
        System.out.println("  TOTAL: $" + v.getTotal());
        System.out.println("Detalle:");
        for (Medicamento m : s.getMedicamentos()) System.out.println("  " + m.linea());
    }

    private static void cargarMedicamentos(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(MedicamentoFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarVentas(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularVentas(p[0], Integer.parseInt(p[1]));
        }
        sc.close();
    }
}
