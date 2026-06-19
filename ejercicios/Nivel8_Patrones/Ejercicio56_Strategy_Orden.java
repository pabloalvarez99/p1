/*
 * Nivel 8 — Ejercicio 56: Strategy (criterio de orden intercambiable)
 *
 * ENUNCIADO:
 *   Ordenar un arreglo de String con criterios intercambiables: ascendente,
 *   descendente, por largo. El metodo ordenar() tiene UN solo loop: el criterio
 *   (encontrar el indice que va en la posicion actual) se delega a la estrategia
 *   -> Strategy + regla del curso "sin loops anidados" (extraer el criterio).
 *
 * SALIDA ESPERADA:
 *   Asc: banana, kiwi, manzana, uva
 *   Desc: uva, manzana, kiwi, banana
 *   PorLargo: uva, kiwi, banana, manzana
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio56_Strategy_Orden.java && java Ejercicio56_Strategy_Orden
 */
public class Ejercicio56_Strategy_Orden {
    public static void main(String[] args) {
        String[] base = { "banana", "kiwi", "manzana", "uva" };
        demo("Asc", base.clone(), new OrdenAsc());
        demo("Desc", base.clone(), new OrdenDesc());
        demo("PorLargo", base.clone(), new OrdenPorLargo());
    }

    private static void demo(String etiqueta, String[] a, EstrategiaOrden estrategia) {
        ordenar(a, estrategia);
        System.out.println(etiqueta + ": " + String.join(", ", a));
    }

    private static void ordenar(String[] a, EstrategiaOrden estrategia) {  // 1 solo loop aqui
        for (int i = 0; i < a.length - 1; i++) {
            int sel = estrategia.seleccionar(a, i);   // criterio extraido a la estrategia
            intercambiar(a, i, sel);
        }
    }

    private static void intercambiar(String[] a, int i, int j) {
        String t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}

interface EstrategiaOrden {
    int seleccionar(String[] a, int desde);   // indice del elemento que debe ir en 'desde'
}

class OrdenAsc implements EstrategiaOrden {
    @Override public int seleccionar(String[] a, int desde) {
        int min = desde;
        for (int i = desde + 1; i < a.length; i++) {
            if (a[i].compareTo(a[min]) < 0) min = i;
        }
        return min;
    }
}

class OrdenDesc implements EstrategiaOrden {
    @Override public int seleccionar(String[] a, int desde) {
        int max = desde;
        for (int i = desde + 1; i < a.length; i++) {
            if (a[i].compareTo(a[max]) > 0) max = i;
        }
        return max;
    }
}

class OrdenPorLargo implements EstrategiaOrden {
    @Override public int seleccionar(String[] a, int desde) {
        int min = desde;
        for (int i = desde + 1; i < a.length; i++) {
            if (a[i].length() < a[min].length()) min = i;
        }
        return min;
    }
}
