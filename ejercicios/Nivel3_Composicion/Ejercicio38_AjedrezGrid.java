package Nivel3_Composicion;

/**
 * ============================================
 * EJERCICIO 38: TABLERO 8x8 + PIEZAS POLIMORFICAS DE AJEDREZ
 * ============================================
 *
 * OBJETIVO: Cada pieza "sabe" su movimiento. Tablero coordina, NO conoce reglas.
 *           Polimorfismo + grid 2D + validación.
 *
 * INSTRUCCIONES:
 * 1. PiezaAj ABSTRACTA:
 *    - color (String) "blanca"/"negra"
 *    - fila, col (int) 0..7
 *    - constructor + getters + setPos(f,c)
 *    - simbolo(): ABSTRACTO retorna char ('T','A','C')
 *    - puedeMoverA(int f, int c): ABSTRACTO
 *      * Asume bordes ya validados por el tablero
 *      * Solo valida la GEOMETRIA del movimiento desde su pos actual
 *      * NO considera obstáculos en el camino para esta práctica
 *    - toString(): "color simbolo (fila,col)"
 *
 * 2. Torre extends PiezaAj:
 *    - simbolo = 'T'
 *    - puedeMoverA: misma fila O misma columna, pero NO la posición actual
 *
 * 3. Alfil extends PiezaAj:
 *    - simbolo = 'A'
 *    - puedeMoverA: |df| == |dc| y no es la pos actual
 *
 * 4. Caballo extends PiezaAj:
 *    - simbolo = 'C'
 *    - puedeMoverA: (|df|=2 && |dc|=1) O (|df|=1 && |dc|=2)
 *
 * 5. Tablero:
 *    - celdas: PiezaAj[8][8]  (puede tener null)
 *    - constructor: todo null
 *    - colocar(PiezaAj p, int f, int c): asigna celda + setPos en pieza
 *    - obtener(int f, int c)
 *    - dentroBordes(f, c): 0 <= f,c < 8
 *    - mover(int f1, int c1, int f2, int c2):
 *      * Valida bordes
 *      * Hay pieza en (f1,c1)?
 *      * pieza.puedeMoverA(f2,c2)
 *      * destino vacío o pieza enemiga (color distinto) → captura permitida
 *      * destino ocupado por pieza misma color → false
 *      * Si todo OK: actualiza grid, llama setPos. Retorna true. Si captura, sobrescribe.
 *      * NO nested loops aquí.
 *    - imprimirFila(int f): String concatenando símbolos o '.'
 *    - mostrar(): for filas que llama imprimirFila(f)
 *
 * 6. En el main:
 *    - Tablero
 *    - Colocar Torre blanca en (0,0)
 *    - Colocar Caballo negro en (3,3)
 *    - Colocar Alfil blanco en (5,5)
 *    - mover(0,0,0,5) → true (torre por fila)
 *    - mover(0,5,5,5) → false (torre no captura propia pieza alfil blanco)
 *    - mover(3,3,5,4) → true (caballo L → casilla vacía)
 *    - mover(5,4,5,5) → false (caballo no se mueve 1 casilla)
 *    - mover(0,5,3,5) → true (torre por columna a casilla vacía)
 *    - mostrar() final
 *
 * SALIDA ESPERADA:
 * Mover (0,0)->(0,5): true
 * Mover (0,5)->(5,5): false
 * Mover (3,3)->(5,4): true
 * Mover (5,4)->(5,5): false
 * Mover (0,5)->(3,5): true
 * Estado final:
 * . . . . . . . .
 * . . . . . . . .
 * . . . . . . . .
 * . . . . . T . .
 * . . . . . . . .
 * . . . . C A . .
 * . . . . . . . .
 * . . . . . . . .
 */

public class Ejercicio38_AjedrezGrid {

    public static void main(String[] args) {
        // TODO
    }
}

abstract class PiezaAj {
    // TODO
}

class Torre extends PiezaAj {
    // TODO
}

class Alfil extends PiezaAj {
    // TODO
}

class Caballo extends PiezaAj {
    // TODO
}

class Tablero {
    // TODO
}
