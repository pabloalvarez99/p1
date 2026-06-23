package logica;

import dominio.Habitacion;
import dominio.HabitacionFactory;
import dominio.Pasajero;
import dominio.PasajeroFactory;
import dominio.SistemaHotel;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * TODA la I/O aqui. Formato config.txt (por bloques):
 *   N
 *   N lineas de habitacion: "S" o "C,cap"
 *   1 linea de pasajeros: "CAT:nombre,CAT:nombre,..."
 *   1 linea con el precio por persona
 */
public class App {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "config.txt";
        SistemaHotel sistema = SistemaHotel.getInstance();
        cargar(sistema, ruta);
        imprimir(sistema);
    }

    private static void cargar(SistemaHotel sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            sistema.agregarHabitacion(HabitacionFactory.crear(sc.nextLine().trim()));
        }
        cargarPasajeros(sistema, sc.nextLine().trim());
        sistema.setPrecio(Integer.parseInt(sc.nextLine().trim()));
        sc.close();
    }

    private static void cargarPasajeros(SistemaHotel sistema, String linea) {
        String[] tokens = linea.split(",");
        for (String t : tokens) {
            Pasajero p = PasajeroFactory.crear(t);
            sistema.alojar(p);   // se procesan en orden de llegada
        }
    }

    private static void imprimir(SistemaHotel sistema) {
        for (Habitacion h : sistema.getHabitaciones()) {
            System.out.println(h.etiqueta());
            imprimirOcupantes(h.getOcupantes());
        }
        System.out.println("Lista de espera:");
        imprimirOcupantes(sistema.getListaEspera());
        System.out.println("Ganancia: " + sistema.getGanancia());
    }

    private static void imprimirOcupantes(java.util.List<Pasajero> pasajeros) {
        for (Pasajero p : pasajeros) {
            System.out.println("      " + p);
        }
    }
}
