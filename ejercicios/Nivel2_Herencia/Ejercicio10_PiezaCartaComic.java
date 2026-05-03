package Nivel2_Herencia;

/**
 * ============================================
 * EJERCICIO 10: PIEZA → CARTA / COMIC (formato Prueba 202610)
 * ============================================
 *
 * OBJETIVO: Replicar EXACTO el patrón Pieza-Carta-Comic de la Prueba más reciente.
 *
 * INSTRUCCIONES:
 * 1. Clase ABSTRACTA Pieza con atributos PROTECTED:
 *    - codigo (String)
 *    - nombre (String)
 *    - anio (int)
 *    - valor (double)
 *
 *    Constructor + getters.
 *    Método abstracto: descripcion(): String
 *    toString(): usa descripcion() (template method)
 *
 * 2. Clase Carta extends Pieza:
 *    - juego (String)
 *    - rareza (int)
 *    - constructor llama super
 *    - descripcion(): "CARTA codigo nombre [juego rareza X] $valor"
 *
 * 3. Clase Comic extends Pieza:
 *    - editorial (String)
 *    - numeroEdicion (int)
 *    - descripcion(): "COMIC codigo nombre [editorial #N] $valor"
 *
 * 4. En el main:
 *    - Pieza[5] mezclando 3 cartas y 2 cómics:
 *      C001 Pikachu 2018 15000 Pokemon 5
 *      CM001 Batman 1990 30000 DC 1
 *      C002 Carta Debil 2020 500 Magic 1
 *      CM002 Comic Nuevo 2018 10000 Marvel 12
 *      C003 Dragon Rojo 2015 25000 YuGiOh 4
 *    - Loop: imprimir cada uno
 *
 * SALIDA ESPERADA:
 * CARTA C001 Pikachu [Pokemon rareza 5] $15000.0
 * COMIC CM001 Batman [DC #1] $30000.0
 * CARTA C002 Carta Debil [Magic rareza 1] $500.0
 * COMIC CM002 Comic Nuevo [Marvel #12] $10000.0
 * CARTA C003 Dragon Rojo [YuGiOh rareza 4] $25000.0
 */

public class Ejercicio10_PiezaCartaComic {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO: clase abstracta Pieza
abstract class Pieza {
    // TODO
}

// TODO: clase Carta
class Carta extends Pieza {
    // TODO
}

// TODO: clase Comic
class Comic extends Pieza {
    // TODO
}
