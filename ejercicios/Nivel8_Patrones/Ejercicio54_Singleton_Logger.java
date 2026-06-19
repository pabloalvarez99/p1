/*
 * Nivel 8 — Ejercicio 54: Singleton (Logger global)
 *
 * ENUNCIADO:
 *   Logger unico accesible desde cualquier metodo. Acumula mensajes en arreglo
 *   fijo y los imprime numerados al final. Demuestra estado compartido: lo que
 *   loguea un metodo lo ve el main (misma instancia).
 *
 * SALIDA ESPERADA:
 *   1. inicio
 *   2. dentro de A
 *   3. fin
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio54_Singleton_Logger.java && java Ejercicio54_Singleton_Logger
 */
public class Ejercicio54_Singleton_Logger {
    public static void main(String[] args) {
        Logger.getInstance().log("inicio");
        metodoA();                              // loguea sin recibir el Logger
        Logger.getInstance().log("fin");
        Logger.getInstance().imprimir();
    }

    private static void metodoA() {
        Logger.getInstance().log("dentro de A");
    }
}

class Logger {
    private static Logger instancia;
    private String[] mensajes = new String[100];
    private int n = 0;

    private Logger() { }

    public static Logger getInstance() {
        if (instancia == null) {
            instancia = new Logger();
        }
        return instancia;
    }

    public void log(String mensaje) {
        if (n >= mensajes.length) return;
        mensajes[n] = mensaje;
        n++;
    }

    public void imprimir() {
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + mensajes[i]);
        }
    }
}
