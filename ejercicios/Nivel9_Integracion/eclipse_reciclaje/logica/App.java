package logica;

import dominio.SistemaFactory;
import dominio.Material;
import dominio.MaterialFactory;
import dominio.PagoVisitor;
import dominio.CodigoLargoVisitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws FileNotFoundException {
        procesar(0, "NORMAL");
        System.out.println();
        procesar(1, "ESTRICTO");
    }

    private static void procesar(int tipo, String titulo) throws FileNotFoundException {
        ISistema s = SistemaFactory.getSistema(tipo);
        cargarMateriales(s, "materiales.txt");
        cargarEntregas(s, "entregas.txt");
        s.aplicarPolitica();

        PagoVisitor pago = new PagoVisitor();
        s.aplicar(pago);
        CodigoLargoVisitor cl = new CodigoLargoVisitor();
        s.aplicar(cl);

        System.out.println(titulo);
        System.out.println("-----------------------------");
        System.out.println("TotalPapelGramajeAlto: " + pago.getPapelGramajeAlto());
        System.out.println("TotalVidrioTransparente: " + pago.getVidrioTransparente());
        System.out.println("TotalGeneral: " + pago.getTotal());
        System.out.println("CodigosMasLargos: " + String.join(" ", cl.getCodigos()));
        System.out.println("ListaMateriales:");
        for (Material m : s.getMateriales()) System.out.println(m.linea());
    }

    private static void cargarMateriales(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(MaterialFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarEntregas(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularKilos(p[0], Integer.parseInt(p[1]));
        }
        sc.close();
    }
}
