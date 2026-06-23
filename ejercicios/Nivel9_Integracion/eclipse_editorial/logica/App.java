package logica;

import dominio.Autor;
import dominio.AutorFactory;
import dominio.Libro;
import dominio.RegaliaVisitor;
import dominio.SistemaImpl;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * TODA la I/O aqui. Join de 2 archivos (autores + libros) cruzados por codigo de autor.
 * Imprime el reporte y lo escribe a reporte.txt. Combina: 2 jerarquias + ranking + escribir archivo.
 */
public class App {
    public static void main(String[] args) throws IOException {
        SistemaImpl sistema = new SistemaImpl();
        cargarAutores(sistema, "autores.txt");
        cargarLibros(sistema, "libros.txt");

        RegaliaVisitor v = new RegaliaVisitor();
        sistema.aplicar(v);

        String reporte = construir(sistema, v);
        System.out.print(reporte);
        escribir("reporte.txt", reporte);
        System.out.println("Reporte escrito en reporte.txt");
    }

    private static String construir(SistemaImpl s, RegaliaVisitor v) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Editorial ===\n");
        sb.append("TotalRegalias: ").append(v.getTotal()).append("\n");
        sb.append("TotalNovelistas: ").append(v.getTotalNovelistas()).append("\n");
        sb.append("RankingPorRegalia:\n");
        int pos = 1;
        for (Autor a : s.ranking()) {
            sb.append(pos).append(". ").append(a.getCodigo()).append(" ").append(a.regalia()).append("\n");
            pos++;
        }
        sb.append("ListaAutores:\n");
        for (Autor a : s.getAutores()) sb.append(a.linea()).append("\n");
        return sb.toString();
    }

    private static void escribir(String ruta, String contenido) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));
        bw.write(contenido);
        bw.close();
    }

    private static void cargarAutores(SistemaImpl s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregarAutor(AutorFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarLibros(SistemaImpl s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.asignarLibro(new Libro(p[0], p[1], Integer.parseInt(p[2]), p[3]));
        }
        sc.close();
    }
}
