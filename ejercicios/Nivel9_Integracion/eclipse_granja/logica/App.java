package logica;

import dominio.SistemaFactory;
import dominio.Animal;
import dominio.AnimalFactory;
import dominio.ValorVisitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws FileNotFoundException {
        procesar(0, "NORMAL");
        System.out.println();
        procesar(1, "CERTIFICADO");
    }

    private static void procesar(int tipo, String titulo) throws FileNotFoundException {
        ISistema s = SistemaFactory.getSistema(tipo);
        cargarAnimales(s, "animales.txt");
        cargarProducciones(s, "producciones.txt");
        s.aplicarPolitica();

        ValorVisitor v = new ValorVisitor();
        s.aplicar(v);

        System.out.println(titulo);
        System.out.println("-----------------------------");
        System.out.println("ValorTotal: " + v.getTotal());
        System.out.println("ValorVacas: " + v.getTotalVacas());
        System.out.println("PromedioUnidades: " + v.getPromedioUnidades());
        System.out.println("ListaAnimales:");
        for (Animal a : s.getAnimales()) System.out.println(a.linea());
    }

    private static void cargarAnimales(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(AnimalFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarProducciones(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularProduccion(p[0], Integer.parseInt(p[1]));
        }
        sc.close();
    }
}
