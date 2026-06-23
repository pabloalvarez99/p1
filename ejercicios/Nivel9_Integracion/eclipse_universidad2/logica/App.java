package logica;

import dominio.Carrera;
import dominio.CarreraFactory;
import dominio.Estudiante;
import dominio.EstudianteFactory;
import dominio.PagoVisitor;
import dominio.SistemaImpl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

/**
 * TODA la I/O aqui. Join de 3 archivos: carreras + estudiantes + inscripciones.
 */
public class App {
    public static void main(String[] args) throws FileNotFoundException {
        SistemaImpl sistema = new SistemaImpl();
        cargarCarreras(sistema, "carreras.txt");
        cargarEstudiantes(sistema, "estudiantes.txt");
        cargarInscripciones(sistema, "inscripciones.txt");

        PagoVisitor pago = new PagoVisitor();
        sistema.aplicar(pago);

        System.out.println("TotalConBeca: " + pago.getTotal());
        System.out.println("TotalPregrado: " + pago.getTotalPregrado());
        System.out.println("CarrerasMasInscritos: " + nombresCarreras(sistema.carrerasMasInscritos()));
        System.out.println("ListaEstudiantes:");
        for (Estudiante e : sistema.getEstudiantes()) System.out.println(e.linea());
    }

    private static String nombresCarreras(List<Carrera> cs) {
        String r = "";
        for (int i = 0; i < cs.size(); i++) {
            r += cs.get(i).getCodigo() + "(" + cs.get(i).getInscritos() + ")";
            if (i < cs.size() - 1) r += " ";
        }
        return r;
    }

    private static void cargarCarreras(SistemaImpl s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregarCarrera(CarreraFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarEstudiantes(SistemaImpl s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregarEstudiante(EstudianteFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarInscripciones(SistemaImpl s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.inscribir(p[0], p[1]);
        }
        sc.close();
    }
}
