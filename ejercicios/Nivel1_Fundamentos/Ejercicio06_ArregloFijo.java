package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 06: ARREGLO FIJO + CANTIDAD
 * ============================================
 *
 * OBJETIVO: Manejo de arreglo fijo con índice de cantidad ocupada.
 *           Patrón base de TODOS los inventarios en pruebas.
 *
 * IMPORTANTE: Las pruebas exigen arreglos fijos (NO ArrayList).
 *
 * INSTRUCCIONES:
 * 1. Clase Libro:
 *    - codigo (String), titulo (String)
 *    - constructor, getters, toString "codigo - titulo"
 *
 * 2. Clase Estanteria:
 *    - libros: arreglo Libro[10]
 *    - cantidad: int (cuántos hay realmente)
 *    - constructor: inicializa arreglo y cantidad = 0
 *    - agregar(Libro l):
 *      * Si cantidad < 10, lo pone en libros[cantidad] y aumenta cantidad
 *      * Retorna true/false
 *    - getCantidad()
 *    - mostrar(): imprime todos los libros (1 loop, hasta cantidad)
 *    - obtenerEnPos(int i): retorna libros[i] o null si fuera de rango
 *
 * 3. En el main:
 *    - Crear estantería
 *    - Agregar 4 libros
 *    - Mostrar todos
 *    - Mostrar cantidad
 *
 * SALIDA ESPERADA:
 * Cantidad: 4
 * L01 - Cien Anios
 * L02 - 1984
 * L03 - El Quijote
 * L04 - Hamlet
 */

public class Ejercicio06_ArregloFijo {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO: clase Libro
class Libro {
    // TODO
}

// TODO: clase Estanteria
class Estanteria {
    // TODO: arreglo fijo y cantidad

    // TODO: constructor

    // TODO: agregar

    // TODO: getCantidad

    // TODO: mostrar

    // TODO: obtenerEnPos
}
