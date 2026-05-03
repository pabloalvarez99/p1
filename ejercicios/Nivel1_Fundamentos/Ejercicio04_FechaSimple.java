package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 04: FECHA PROPIA
 * ============================================
 *
 * OBJETIVO: Comparación entre objetos del mismo tipo. Sale en pruebas con fechas.
 *
 * INSTRUCCIONES:
 * 1. Clase Fecha con atributos PRIVADOS:
 *    - anio, mes, dia (int)
 *
 * 2. Implementar:
 *    - Constructor (anio, mes, dia)
 *    - getters
 *    - antesDe(Fecha otra): retorna true si this < otra
 *    - igualA(Fecha otra): true si todos los campos iguales
 *    - despuesDe(Fecha otra): true si this > otra
 *    - estaEnRango(Fecha desde, Fecha hasta):
 *      * true si this >= desde && this <= hasta
 *    - toString(): "anio-mes-dia" (ej "2026-05-02")
 *
 * 3. En el main:
 *    - Fecha f1 = 2026-01-15
 *    - Fecha f2 = 2026-05-20
 *    - Fecha f3 = 2026-05-20
 *    - f1 antes de f2? (true)
 *    - f2 igual f3? (true)
 *    - f3 después f1? (true)
 *    - f2 en rango [f1, f3]? (true)
 *
 * SALIDA ESPERADA:
 * 2026-1-15 antes de 2026-5-20? true
 * 2026-5-20 igual 2026-5-20? true
 * 2026-5-20 despues 2026-1-15? true
 * 2026-5-20 en rango [2026-1-15, 2026-5-20]? true
 */

public class Ejercicio04_FechaSimple {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO: clase Fecha
class Fecha {
    // TODO: atributos

    // TODO: constructor

    // TODO: getters

    // TODO: antesDe

    // TODO: igualA

    // TODO: despuesDe

    // TODO: estaEnRango

    // TODO: toString
}
