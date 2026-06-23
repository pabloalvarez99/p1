package logica;

import dominio.CuentaFactory;
import dominio.SistemaBancoImpl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "cuentas.txt";   // raiz del proyecto en Eclipse
        ISistemaBanco sistema = new SistemaBancoImpl();            // contra la interfaz
        cargar(sistema, ruta);
        sistema.aplicarComision();
        System.out.print(sistema.reporte());
        System.out.println("Saldo total: $" + sistema.saldoTotal());
    }

    private static void cargar(ISistemaBanco sistema, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            sistema.agregarCuenta(CuentaFactory.crear(p[0], p[1], Double.parseDouble(p[2])));
        }
        sc.close();
    }
}
