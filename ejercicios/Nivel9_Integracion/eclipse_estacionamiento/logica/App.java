package logica;

import dominio.SistemaFactory;
import dominio.Vehiculo;
import dominio.VehiculoFactory;
import dominio.GananciaVisitor;
import dominio.PatenteLargaVisitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * TODA la I/O aqui. Procesa el sistema NORMAL (tipo 0) y el ALTERNATIVO (tipo 1),
 * cada uno creado por SistemaFactory. Lee vehiculos.txt + estacionamiento.txt (join).
 */
public class App {
    public static void main(String[] args) throws FileNotFoundException {
        procesar(0, "NORMAL");
        System.out.println();
        procesar(1, "ALTERNATIVA");
    }

    private static void procesar(int tipo, String titulo) throws FileNotFoundException {
        ISistema sistema = SistemaFactory.getSistema(tipo);
        cargarVehiculos(sistema, "vehiculos.txt");
        cargarTiempos(sistema, "estacionamiento.txt");
        sistema.aplicarPolitica();

        GananciaVisitor g = new GananciaVisitor();
        sistema.aplicar(g);
        PatenteLargaVisitor pl = new PatenteLargaVisitor();
        sistema.aplicar(pl);

        System.out.println(titulo);
        System.out.println("-----------------------------");
        System.out.println("GananciaAutosMasSeisAsientos: " + g.getAutosMasSeis());
        System.out.println("GananciaCamionesMenosDosToneladas: " + g.getCamionesMenosDos());
        System.out.println("GananciaTotal: " + g.getTotal());
        System.out.println("PatentesMasLargas: " + String.join(" ", pl.getPatentes()));
        System.out.println("ListaVehiculosConDuenos:");
        imprimirLista(sistema);
    }

    private static void cargarVehiculos(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(VehiculoFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarTiempos(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularTiempo(p[0], Integer.parseInt(p[1]));   // acumula si la patente se repite
        }
        sc.close();
    }

    private static void imprimirLista(ISistema s) {
        for (Vehiculo v : s.getVehiculos()) {
            System.out.println(v.linea());
        }
    }
}
