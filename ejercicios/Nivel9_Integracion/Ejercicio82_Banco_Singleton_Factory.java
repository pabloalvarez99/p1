/*
 * Nivel 9 — Ejercicio 82: Banco (TWIST: Singleton como sistema + Factory + polimorfismo)
 *
 * ENUNCIADO:
 *   Banco es un SINGLETON (una sola instancia global). Lee data/movimientos.txt
 *   ("tipo;monto"). Factory crea Deposito/Retiro; cada movimiento "sabe" cómo
 *   aplicarse al saldo (polimorfismo). Demostrar instancia única.
 *
 * SALIDA ESPERADA:
 *   Misma instancia? true
 *   Procesados: 4 movimientos
 *   Saldo final: $1000.0
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio82_Banco_Singleton_Factory.java && java Ejercicio82_Banco_Singleton_Factory
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio82_Banco_Singleton_Factory {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/movimientos.txt";
        Banco b1 = Banco.getInstance();
        Banco b2 = Banco.getInstance();
        System.out.println("Misma instancia? " + (b1 == b2));

        procesarArchivo(ruta);                      // usa la misma instancia global
        System.out.println("Procesados: " + Banco.getInstance().getCount() + " movimientos");
        System.out.println("Saldo final: $" + Banco.getInstance().getSaldo());
    }

    private static void procesarArchivo(String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            Banco.getInstance().procesar(MovimientoFactory.crear(p[0], Double.parseDouble(p[1])));
        }
        sc.close();
    }
}

class Banco {
    private static Banco instancia;
    private double saldo = 0;
    private int count = 0;

    private Banco() { }

    public static Banco getInstance() {
        if (instancia == null) instancia = new Banco();
        return instancia;
    }

    public void procesar(Movimiento m) {
        saldo = m.aplicar(saldo);                   // polimórfico: cada tipo sabe
        count++;
    }

    public double getSaldo() { return saldo; }
    public int getCount() { return count; }
}

abstract class Movimiento {
    protected double monto;
    protected Movimiento(double monto) { this.monto = monto; }
    public abstract double aplicar(double saldo);
}

class Deposito extends Movimiento {
    public Deposito(double monto) { super(monto); }
    @Override public double aplicar(double saldo) { return saldo + monto; }
}

class Retiro extends Movimiento {
    public Retiro(double monto) { super(monto); }
    @Override public double aplicar(double saldo) { return monto <= saldo ? saldo - monto : saldo; }
}

class MovimientoFactory {
    public static Movimiento crear(String tipo, double monto) {
        return switch (tipo.toLowerCase()) {
            case "deposito" -> new Deposito(monto);
            case "retiro"   -> new Retiro(monto);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
