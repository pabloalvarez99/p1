/*
 * Nivel 7 — Ejercicio 60: IPila + PilaArray (LIFO sobre arreglo fijo)
 *
 * ENUNCIADO:
 *   Contrato IPila (push, pop, peek, vacia, tamano). PilaArray con tope por
 *   indice. pop/peek sobre pila vacia devuelven null (sin romper). main usa
 *   solo la interfaz.
 *
 * SALIDA ESPERADA:
 *   peek: c
 *   pop: c
 *   pop: b
 *   tamano: 1
 *   vacia: false
 *   pop: a
 *   vacia: true
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio60_IPila_Array.java && java Ejercicio60_IPila_Array
 */
public class Ejercicio60_IPila_Array {
    public static void main(String[] args) {
        IPila pila = new PilaArray(5);
        pila.push("a");
        pila.push("b");
        pila.push("c");
        System.out.println("peek: " + pila.peek());
        System.out.println("pop: " + pila.pop());
        System.out.println("pop: " + pila.pop());
        System.out.println("tamano: " + pila.tamano());
        System.out.println("vacia: " + pila.vacia());
        System.out.println("pop: " + pila.pop());
        System.out.println("vacia: " + pila.vacia());
    }
}

interface IPila {
    boolean push(String x);
    String pop();
    String peek();
    boolean vacia();
    int tamano();
}

class PilaArray implements IPila {
    private String[] datos;
    private int tope = 0;   // apunta a la siguiente posicion libre

    public PilaArray(int capacidad) {
        datos = new String[capacidad];
    }

    @Override
    public boolean push(String x) {
        if (tope >= datos.length) return false;   // lleno
        datos[tope] = x;
        tope++;
        return true;
    }

    @Override
    public String pop() {
        if (vacia()) return null;
        tope--;
        String x = datos[tope];
        datos[tope] = null;
        return x;
    }

    @Override
    public String peek() {
        if (vacia()) return null;
        return datos[tope - 1];
    }

    @Override
    public boolean vacia() {
        return tope == 0;
    }

    @Override
    public int tamano() {
        return tope;
    }
}
