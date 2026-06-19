/*
 * Nivel 9 — Ejercicio 79: Torneo (TWIST: tabla/ranking por selección, sin sort)
 *
 * ENUNCIADO:
 *   Leer data/equipos_liga.txt ("nombre;ganados;empatados;perdidos"). Puntos =
 *   3*ganados + empatados. Imprimir la tabla ordenada DESC por puntos usando
 *   selección directa (método indiceMax extraído -> SIN loop anidado, SIN sort
 *   de librería). Es la curva más común y donde se pierden puntos.
 *
 * SALIDA ESPERADA:
 *   === Tabla ===
 *   1. Tiburones - 19 pts
 *   2. Pumas - 18 pts
 *   3. Leones - 17 pts
 *   4. Condores - 12 pts
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio79_Torneo_Tabla_Ranking.java && java Ejercicio79_Torneo_Tabla_Ranking
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio79_Torneo_Tabla_Ranking {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/equipos_liga.txt";
        ISistemaTorneo sistema = new SistemaTorneoImpl();
        cargar(sistema, ruta);
        System.out.print(sistema.tabla());
    }

    private static void cargar(ISistemaTorneo sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            sistema.agregar(new Equipo(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3])));
        }
        sc.close();
    }
}

interface ISistemaTorneo {
    void agregar(Equipo e);
    String tabla();
}

class Equipo {
    private String nombre;
    private int ganados, empatados, perdidos;
    public Equipo(String nombre, int g, int e, int p) {
        this.nombre = nombre; this.ganados = g; this.empatados = e; this.perdidos = p;
    }
    public String getNombre() { return nombre; }
    public int puntos() { return 3 * ganados + empatados; }
}

class SistemaTorneoImpl implements ISistemaTorneo {
    private Equipo[] equipos = new Equipo[100];
    private int n = 0;

    @Override public void agregar(Equipo e) {
        if (n < equipos.length) { equipos[n] = e; n++; }
    }

    @Override public String tabla() {
        Equipo[] orden = ordenarPorPuntos();
        String r = "=== Tabla ===\n";
        for (int i = 0; i < orden.length; i++) {
            r += (i + 1) + ". " + orden[i].getNombre() + " - " + orden[i].puntos() + " pts\n";
        }
        return r;
    }

    private Equipo[] ordenarPorPuntos() {                 // selección directa, sin sort
        Equipo[] t = java.util.Arrays.copyOf(equipos, n);
        for (int i = 0; i < t.length - 1; i++) {
            int sel = indiceMax(t, i);
            intercambiar(t, i, sel);
        }
        return t;
    }

    private int indiceMax(Equipo[] t, int desde) {        // método extraído -> sin loop anidado
        int max = desde;
        for (int i = desde + 1; i < t.length; i++) {
            if (t[i].puntos() > t[max].puntos()) max = i;
        }
        return max;
    }

    private void intercambiar(Equipo[] t, int i, int j) {
        Equipo tmp = t[i]; t[i] = t[j]; t[j] = tmp;
    }
}
