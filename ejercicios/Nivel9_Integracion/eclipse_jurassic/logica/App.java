package logica;

import dominio.Dinosaurio;
import dominio.DinosaurioFactory;
import dominio.EstadisticasVisitor;
import dominio.AdaptacionVisitor;
import dominio.SistemaImpl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * TODA la I/O vive aqui (lectura de archivo + impresion), como exige el curso.
 * El dominio/Sistema solo calculan y devuelven datos.
 */
public class App {
    private static final String[] ESPECIES = { "Tiranosaurio", "Triceratops", "Velociraptor", "Brachiosaurus" };

    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "fauna.txt";
        ISistema sistema = new SistemaImpl();
        cargar(sistema, ruta);

        EstadisticasVisitor stats = new EstadisticasVisitor();
        sistema.aplicar(stats);

        AdaptacionVisitor adap = new AdaptacionVisitor();
        sistema.aplicar(adap);

        imprimirConteo(stats);
        imprimirRecords(stats);
        imprimirAdaptacion(adap);
    }

    private static void cargar(ISistema sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            sistema.agregar(crear(linea));
        }
        sc.close();
    }

    // id,especie,peso,altura,velocidad,region,extra  (CSV con COMA, como el examen real)
    private static Dinosaurio crear(String linea) {
        String[] p = linea.split(",");
        return DinosaurioFactory.crear(
                Integer.parseInt(p[0]), p[1],
                Double.parseDouble(p[2]), Double.parseDouble(p[3]), Double.parseDouble(p[4]),
                p[5], p[6]);
    }

    private static void imprimirConteo(EstadisticasVisitor s) {
        System.out.println("=== Conteo por hemisferio ===");
        System.out.println("Norte -> " + lineasConteo(s.getNorte()));
        System.out.println("Sur -> " + lineasConteo(s.getSur()));
    }

    private static String lineasConteo(int[] c) {
        String r = "";
        for (int i = 0; i < ESPECIES.length; i++) {
            r += ESPECIES[i] + ": " + c[i];
            if (i < ESPECIES.length - 1) r += ", ";
        }
        return r;
    }

    private static void imprimirRecords(EstadisticasVisitor s) {
        System.out.println("=== Records ===");
        System.out.println("Mas pesado: " + ficha(s.getMasPesado()) + " (" + s.getMasPesado().getPeso() + " kg)");
        System.out.println("Mas alto: " + ficha(s.getMasAlto()) + " (" + s.getMasAlto().getAltura() + " m)");
        System.out.println("Mas veloz: " + ficha(s.getMasVeloz()) + " (" + s.getMasVeloz().getVelocidad() + " km/h)");
    }

    private static void imprimirAdaptacion(AdaptacionVisitor a) {
        System.out.println("=== Adaptacion ===");
        System.out.println("Mayor tasa de adaptacion: " + ficha(a.getMejor()) + " (" + a.getMejorValor() + ")");
    }

    private static String ficha(Dinosaurio d) {
        return "#" + d.getId() + " " + d.especie();
    }
}
