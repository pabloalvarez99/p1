/*
 * Nivel 7 — Ejercicio 61: ICola + ColaCircular (FIFO sobre arreglo fijo)
 *
 * ENUNCIADO:
 *   Contrato ICola (encolar, desencolar, frente, vacia, tamano). ColaCircular
 *   con indices head/tail y contador; tail da la vuelta (modulo capacidad).
 *   encolar en cola llena -> false. desencolar/frente en vacia -> null.
 *
 * SALIDA ESPERADA:
 *   encolar D (lleno): false
 *   frente: A
 *   desencolar: A
 *   desencolar: B
 *   encolar D: true
 *   tamano: 2
 *   desencolar: C
 *   desencolar: D
 *   desencolar (vacia): null
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio61_ICola_Circular.java && java Ejercicio61_ICola_Circular
 */
public class Ejercicio61_ICola_Circular {
    public static void main(String[] args) {
        ICola cola = new ColaCircular(3);
        cola.encolar("A");
        cola.encolar("B");
        cola.encolar("C");                                  // llena
        System.out.println("encolar D (lleno): " + cola.encolar("D"));
        System.out.println("frente: " + cola.frente());
        System.out.println("desencolar: " + cola.desencolar());
        System.out.println("desencolar: " + cola.desencolar());
        System.out.println("encolar D: " + cola.encolar("D"));   // reusa espacio (wrap)
        System.out.println("tamano: " + cola.tamano());
        System.out.println("desencolar: " + cola.desencolar());
        System.out.println("desencolar: " + cola.desencolar());
        System.out.println("desencolar (vacia): " + cola.desencolar());
    }
}

interface ICola {
    boolean encolar(String x);
    String desencolar();
    String frente();
    boolean vacia();
    int tamano();
}

class ColaCircular implements ICola {
    private String[] datos;
    private int head = 0;
    private int tail = 0;
    private int count = 0;

    public ColaCircular(int capacidad) {
        datos = new String[capacidad];
    }

    @Override
    public boolean encolar(String x) {
        if (count == datos.length) return false;   // llena
        datos[tail] = x;
        tail = (tail + 1) % datos.length;          // da la vuelta
        count++;
        return true;
    }

    @Override
    public String desencolar() {
        if (vacia()) return null;
        String x = datos[head];
        datos[head] = null;
        head = (head + 1) % datos.length;
        count--;
        return x;
    }

    @Override
    public String frente() {
        if (vacia()) return null;
        return datos[head];
    }

    @Override
    public boolean vacia() {
        return count == 0;
    }

    @Override
    public int tamano() {
        return count;
    }
}
