package Nivel3_Composicion;

/**
 * ============================================
 * EJERCICIO 16: GRID 2D + MOVIMIENTO N/S/E/O
 * ============================================
 *
 * OBJETIVO: Patrón Mapaches / Gran Guerra. Matriz NxN, jugador se mueve, valida bordes.
 *           SIN nested loops en lógica de movimiento.
 *
 * INSTRUCCIONES:
 * 1. Mapache:
 *    - rut (int), nombre (String), masa (int)
 *    - constructor + getters + alimentar() (masa *= 1.10) + toString()
 *
 * 2. Mundo:
 *    - tamano (int)
 *    - celdas: Mapache[][] de tamano x tamano (puede tener null)
 *    - constructor (tamano)
 *    - colocarMapache(int fila, int col, Mapache m)
 *    - obtener(int fila, int col): retorna mapache o null
 *    - posicionValida(int fila, int col): chequea bordes
 *    - mover(int fila, int col, char direccion):
 *      * direccion: 'N','S','E','O'
 *      * calcula nueva posición. Si inválida, retorna false
 *      * Si destino vacío, mueve mapache
 *      * Si destino tiene otro mapache, BATALLA: gana mayor masa.
 *        Perdedor desaparece (se vuelve null en su celda).
 *      * Retorna true si se movió
 *    - cantidadMapaches(): cuántos no-null en el grid
 *      * 1 método auxiliar contarFila(int f) + 1 loop afuera. NO doble for.
 *    - mostrar()
 *
 * 3. En el main:
 *    - Mundo 5x5
 *    - Colocar mapaches:
 *      Pedro (1500) en (2,2)
 *      Ana (2000) en (2,3)  // batalla cuando Pedro va Este
 *      Luis (900) en (4,4)
 *    - mover Pedro Este (Pedro 1500 vs Ana 2000 → gana Ana)
 *    - Mostrar cantidad mapaches (2)
 *    - Mostrar grid
 *
 * SALIDA ESPERADA (formato libre, contenido):
 * Cantidad mapaches: 2
 * (verás Ana en (2,3) y Luis en (4,4))
 */

public class Ejercicio16_GridYMovimiento {

    public static void main(String[] args) {
        // TODO
    }
}

class Mapache {
    // TODO
}

class Mundo {
    // TODO
}
