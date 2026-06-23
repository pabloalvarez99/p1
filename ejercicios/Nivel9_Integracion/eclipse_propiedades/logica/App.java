package logica;

import dominio.BienRaizFactory;
import dominio.IngresoSinAdminVisitor;
import dominio.IngresoConAdminVisitor;
import dominio.SistemaImpl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * TODA la I/O aqui. Lee propiedades.txt (CSV con coma, atributos diferenciales opcionales),
 * aplica los 2 visitors (sin/con administracion) e imprime los ingresos por tipo, redondeados.
 */
public class App {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "propiedades.txt";
        ISistema sistema = new SistemaImpl();
        cargar(sistema, ruta);

        IngresoSinAdminVisitor sin = new IngresoSinAdminVisitor();
        sistema.aplicar(sin);
        IngresoConAdminVisitor con = new IngresoConAdminVisitor();
        sistema.aplicar(con);

        System.out.println("Ingresos sin Administracion");
        System.out.println("  Casa Independiente: $" + Math.round(sin.getCasaIndependiente()));
        System.out.println("  Casa en Condominio: $" + Math.round(sin.getCasaCondominio()));
        System.out.println("  Casa de Uso Comercial: $" + Math.round(sin.getCasaUsoComercial()));
        System.out.println("  Departamento: $" + Math.round(sin.getDepartamento()));
        System.out.println("  Espacio Comercial: $" + Math.round(sin.getEspacioComercial()));
        System.out.println("Ingresos con Administracion");
        System.out.println("  Casa Independiente: $" + Math.round(con.getCasaIndependiente()));
        System.out.println("  Casa en Condominio: $" + Math.round(con.getCasaCondominio()));
        System.out.println("  Casa de Uso Comercial: $" + Math.round(con.getCasaUsoComercial()));
        System.out.println("  Departamento: $" + Math.round(con.getDepartamento()));
        System.out.println("  Espacio Comercial: $" + Math.round(con.getEspacioComercial()));
    }

    private static void cargar(ISistema sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            sistema.agregar(BienRaizFactory.crear(linea.split(",")));
        }
        sc.close();
    }
}
