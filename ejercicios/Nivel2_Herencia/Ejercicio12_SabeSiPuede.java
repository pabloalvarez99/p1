package Nivel2_Herencia;

/**
 * ============================================
 * EJERCICIO 12: "CADA TIPO SABE SI PUEDE" (patrón Coleccionista)
 * ============================================
 *
 * OBJETIVO: TIP literal de la prueba 202610: "Cada tipo de pieza sabe si puede entrar".
 *           Padre define método abstracto puedeEntrarEn(Filtro). Cada hija lo decide.
 *           SIN instanceof.
 *
 * INSTRUCCIONES:
 * 1. Clase Filtro (simple, contenedor de criterios):
 *    - palabraClaveJuego (String) // para temática cartas
 *    - editorialBuscada (String)  // para temática cómics
 *    - rarezaMinima (int)         // para rareza cartas
 *    - edicionMinima (int)        // para rareza cómics
 *    - esTematica (boolean)       // true=temática, false=rareza
 *    - constructor único con todos los params + getters
 *
 * 2. Clase ABSTRACTA Pieza2:
 *    - codigo (String), valor (double)
 *    - constructor + getters
 *    - puedeEntrarEn(Filtro f): ABSTRACTO retorna boolean
 *    - toString()
 *
 * 3. Clase Carta2 extends Pieza2:
 *    - juego (String), rareza (int)
 *    - puedeEntrarEn(Filtro f):
 *      * si f.esTematica: juego.contains(f.palabraClaveJuego)
 *      * si NO: rareza >= f.rarezaMinima
 *
 * 4. Clase Comic2 extends Pieza2:
 *    - editorial (String), edicion (int)
 *    - puedeEntrarEn(Filtro f):
 *      * si f.esTematica: editorial.equals(f.editorialBuscada)
 *      * si NO: edicion >= f.edicionMinima
 *
 * 5. En el main:
 *    - Pieza2[4]:
 *      Carta2("C001", 15000, "Pokemon", 5)
 *      Carta2("C002", 500, "Magic", 1)
 *      Comic2("CM001", 30000, "DC", 1)
 *      Comic2("CM002", 18000, "Marvel", 45)
 *    - Filtro 1 = temática "Poke" / "Marvel"
 *    - Filtro 2 = rareza min 4 / edicion min 10
 *    - Para cada filtro, loop e imprimir cuáles cumplen
 *
 * SALIDA ESPERADA:
 * Filtro tematico (Poke/Marvel):
 *   C001 cumple
 *   CM002 cumple
 * Filtro rareza (min rareza 4, min edicion 10):
 *   C001 cumple
 *   CM002 cumple
 */

public class Ejercicio12_SabeSiPuede {

    public static void main(String[] args) {
        // TODO
    }
}

class Filtro {
    // TODO
}

abstract class Pieza2 {
    // TODO
}

class Carta2 extends Pieza2 {
    // TODO
}

class Comic2 extends Pieza2 {
    // TODO
}
