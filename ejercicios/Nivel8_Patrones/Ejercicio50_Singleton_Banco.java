/*
 * Nivel 8 — Ejercicio 50: Singleton (Banco con instancia unica)
 *
 * ENUNCIADO:
 *   Banco debe tener UNA sola instancia compartida en todo el programa.
 *   Constructor privado + instancia static + getInstance(). Registrar cuentas
 *   en arreglo fijo. Demostrar que dos referencias son el mismo objeto.
 *
 * SALIDA ESPERADA:
 *   Misma instancia? true
 *   Total cuentas (via b2): 2
 *   Banco[2 cuentas]
 *
 * CLAVE:
 *   - ctor privado  -> nadie mas puede hacer 'new Banco()'
 *   - getInstance() -> punto de acceso global, init perezoso
 *   - estado compartido: lo que registra b1 lo ve b2 (mismo objeto)
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio50_Singleton_Banco.java && java Ejercicio50_Singleton_Banco
 */
public class Ejercicio50_Singleton_Banco {
    public static void main(String[] args) {
        Banco b1 = Banco.getInstance();
        Banco b2 = Banco.getInstance();
        System.out.println("Misma instancia? " + (b1 == b2));

        b1.registrar("Ana", 1000);
        b2.registrar("Beto", 2000);             // b2 == b1 -> suma al mismo estado
        System.out.println("Total cuentas (via b2): " + b2.cantidad());
        System.out.println(b1);
    }
}

class Banco {
    private static Banco instancia;             // unica instancia
    private String[] titulares = new String[100];
    private double[] saldos = new double[100];
    private int n = 0;

    private Banco() { }                          // ctor privado

    public static Banco getInstance() {          // acceso global + init perezoso
        if (instancia == null) {
            instancia = new Banco();
        }
        return instancia;
    }

    public void registrar(String titular, double saldo) {
        if (n >= titulares.length) return;       // validacion capacidad
        titulares[n] = titular;
        saldos[n] = saldo;
        n++;
    }

    public int cantidad() {
        return n;
    }

    @Override
    public String toString() {
        return "Banco[" + n + " cuentas]";
    }
}
