package logica;

import dominio.SistemaFactory;
import dominio.Plan;
import dominio.PlanFactory;
import dominio.FacturaVisitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** TODA la I/O aqui. Procesa las 3 variantes de Sistema (Normal/Tope/Promocion). */
public class App {
    public static void main(String[] args) throws FileNotFoundException {
        procesar(0, "NORMAL");
        System.out.println();
        procesar(1, "TOPE");
        System.out.println();
        procesar(2, "PROMOCION");
    }

    private static void procesar(int tipo, String titulo) throws FileNotFoundException {
        ISistema s = SistemaFactory.getSistema(tipo);
        cargarClientes(s, "clientes.txt");
        cargarConsumos(s, "consumos.txt");
        s.aplicarPolitica();

        FacturaVisitor f = new FacturaVisitor();
        s.aplicar(f);

        System.out.println(titulo);
        System.out.println("-----------------------------");
        System.out.println("TotalFibra: " + f.getTotalFibra());
        System.out.println("TotalGeneral: " + f.getTotal());
        System.out.println("ListaPlanes:");
        for (Plan p : s.getPlanes()) System.out.println(p.linea());
    }

    private static void cargarClientes(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(PlanFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarConsumos(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularConsumo(p[0], Integer.parseInt(p[1]));
        }
        sc.close();
    }
}
