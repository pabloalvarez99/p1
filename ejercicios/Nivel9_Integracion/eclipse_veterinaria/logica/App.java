package logica;

import dominio.Paciente;
import dominio.PacienteFactory;
import dominio.CobroVisitor;
import dominio.SistemaImpl;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * TODA la I/O aqui. Lee pacientes.txt + consultas.txt (join+acumular), calcula con
 * Visitor, imprime por pantalla Y escribe el reporte a reporte.txt (BufferedWriter).
 */
public class App {
    public static void main(String[] args) throws IOException {
        SistemaImpl sistema = new SistemaImpl();
        cargarPacientes(sistema, "pacientes.txt");
        cargarConsultas(sistema, "consultas.txt");

        CobroVisitor cobro = new CobroVisitor();
        sistema.aplicar(cobro);

        String reporte = construirReporte(sistema, cobro);
        System.out.print(reporte);              // pantalla
        escribir("reporte.txt", reporte);       // archivo
        System.out.println("Reporte escrito en reporte.txt");
    }

    private static String construirReporte(SistemaImpl s, CobroVisitor c) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Veterinaria ===\n");
        sb.append("TotalGeneral: ").append(c.getTotal()).append("\n");
        sb.append("TotalPerrosGrandes: ").append(c.getTotalPerrosGrandes()).append("\n");
        sb.append("Conteo -> ").append(c.conteo()).append("\n");
        sb.append("ListaPacientes:\n");
        for (Paciente p : s.getPacientes()) sb.append(p.linea()).append("\n");
        return sb.toString();
    }

    private static void escribir(String ruta, String contenido) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));
        bw.write(contenido);
        bw.close();
    }

    private static void cargarPacientes(SistemaImpl s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(PacienteFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarConsultas(SistemaImpl s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularConsultas(p[0], Integer.parseInt(p[1]));
        }
        sc.close();
    }
}
