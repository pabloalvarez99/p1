package logica;

import dominio.SistemaFactory;
import dominio.Jugador;
import dominio.JugadorFactory;
import dominio.PremioVisitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

/**
 * TODA la I/O aqui. Menu que primero pide el tipo de torneo (0/1), crea el Sistema
 * con SistemaFactory, y luego ofrece consultas. Combina: Factory de Sistemas + menu
 * CLI + Visitor (premios) + ranking. Guarda hasNextLine().
 */
public class App {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner in = new Scanner(System.in);
        boolean correr = true;
        while (correr && in.hasNextLine()) {
            menu();
            String op = in.nextLine().trim();
            switch (op) {
                case "1" -> reporte(0, "NORMAL");
                case "2" -> reporte(1, "CLASIFICATORIO");
                case "0" -> { System.out.println("Saliendo"); correr = false; }
                default  -> System.out.println("Opcion invalida");
            }
        }
    }

    private static void reporte(int tipo, String titulo) throws FileNotFoundException {
        ISistema s = SistemaFactory.getSistema(tipo);
        cargarJugadores(s, "jugadores.txt");
        cargarPartidas(s, "partidas.txt");
        s.aplicarPolitica();

        PremioVisitor v = new PremioVisitor();
        s.aplicar(v);

        System.out.println("== " + titulo + " ==");
        System.out.println("TotalPremios: " + v.getTotal());
        System.out.println("TotalFps: " + v.getTotalFps());
        System.out.println("Ranking:");
        imprimirRanking(s.ranking());
    }

    private static void imprimirRanking(List<Jugador> orden) {
        int pos = 1;
        for (Jugador j : orden) {
            System.out.println(pos + ". " + j.getCodigo() + " " + j.getPremio());
            pos++;
        }
    }

    private static void menu() {
        System.out.println("--- TORNEO ESPORTS ---");
        System.out.println("1. Reporte torneo NORMAL");
        System.out.println("2. Reporte torneo CLASIFICATORIO");
        System.out.println("0. Salir");
    }

    private static void cargarJugadores(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            s.agregar(JugadorFactory.crear(l.split(",")));
        }
        sc.close();
    }

    private static void cargarPartidas(ISistema s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(",");
            s.acumularPartidas(p[0], Integer.parseInt(p[1]));
        }
        sc.close();
    }
}
