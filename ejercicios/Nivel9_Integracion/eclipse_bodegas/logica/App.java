package logica;

import dominio.SistemaFactory;
import dominio.Paquete;
import dominio.PaqueteFactory;
import dominio.CostoVisitor;
import dominio.CodigoLargoVisitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws FileNotFoundException {
        procesar(0, "NORMAL");
        System.out.println();
        procesar(1, "ALTERNATIVA");
    }

    private static void procesar(int tipo, String titulo) throws FileNotFoundException {
        ISistema s = SistemaFactory.getSistema(tipo);
        cargarPaquetes(s, "paquetes.txt");
        cargarDias(s, "almacenamiento.txt");
        s.aplicarPolitica();

        CostoVisitor c = new CostoVisitor();
        s.aplicar(c);
        CodigoLargoVisitor cl = new CodigoLargoVisitor();
        s.aplicar(cl);

        System.out.println(titulo);
        System.out.println("-----------------------------");
        System.out.println("TotalFragilesNivelMayor2: " + c.getFragilesNivelMayor2());
        System.out.println("TotalRefrigeradosTempBajo0: " + c.getRefrigeradosTempBajo0());
        System.out.println("TotalGeneral: " + c.getTotal());
        System.out.println("CodigosMasLargos: " + String.join(" ", cl.getCodigos()));
        System.out.println("ListaPaquetes:");
        for (Paquete p : s.getPaquetes()) System.out.println(p.linea());
    }

    private static void cargarPaquetes(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(PaqueteFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarDias(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularDias(p[0], Integer.parseInt(p[1]));
        }
        sc.close();
    }
}
