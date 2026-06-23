package logica;

import dominio.SistemaFactory;
import dominio.Banda;
import dominio.BandaFactory;
import dominio.CachetVisitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws FileNotFoundException {
        procesar(0, "NORMAL");
        System.out.println();
        procesar(1, "REDUCIDO");
    }

    private static void procesar(int tipo, String titulo) throws FileNotFoundException {
        ISistema s = SistemaFactory.getSistema(tipo);
        cargarBandas(s, "bandas.txt");
        cargarPresentaciones(s, "presentaciones.txt");
        s.aplicarPolitica();

        CachetVisitor c = new CachetVisitor();
        s.aplicar(c);   // calcula y guarda el cachet en cada banda

        System.out.println(titulo);
        System.out.println("-----------------------------");
        System.out.println("TotalRockRuidosas: " + c.getRockRuidosas());
        System.out.println("TotalGeneral: " + c.getTotal());
        System.out.println("RankingPorCachet:");
        imprimirRanking(s.ranking());
        System.out.println("ListaBandas:");
        for (Banda b : s.getBandas()) System.out.println(b.linea());
    }

    private static void imprimirRanking(List<Banda> orden) {
        int pos = 1;
        for (Banda b : orden) {
            System.out.println(pos + ". " + b.getId() + " " + b.getCachet());
            pos++;
        }
    }

    private static void cargarBandas(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(BandaFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarPresentaciones(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularMinutos(p[0], Integer.parseInt(p[1]));
        }
        sc.close();
    }
}
