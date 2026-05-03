package Nivel6_Examenes_Completos;

/**
 * ============================================
 * EJERCICIO 28: PRUEBA REAL — MAPACHES CELULARES
 * ============================================
 *
 * FUENTE: Prueba 1 - POO.pdf (P2)
 *
 * ENUNCIADO:
 *   Mundo cuadricular NxN. Cada celda 0 o 1 mapache.
 *   Lectura desde 2 archivos:
 *     data/mapaches.txt: primera línea N, luego rut,nombre,masa
 *     data/mapaches_posiciones.txt: primera línea N, luego matriz NxN con RUTs (0 = vacía)
 *
 *   Juego 2 jugadores por turnos. Acciones:
 *     - Rendirse (pierde, gana el otro)
 *     - Mover mapache (pide N/S/E/O). Si destino dentro del mundo:
 *       * Si vacío, mapache se mueve
 *       * Si ocupado: BATALLA. Gana mayor masa. Perdedor desaparece.
 *     - Alimentar mapache (masa *= 1.10)
 *     - Ver info mapache (rut, nombre, masa, posición)
 *
 *   Termina cuando solo queda 1 mapache (gana quien hizo la última acción)
 *   o cuando alguien se rinde.
 *
 * RESTRICCIONES:
 *   - OO completo
 *   - Sin nested loops — extraer funciones
 *   - Usar referencias (NO copiar)
 *
 * ARCHIVOS:
 *   data/mapaches.txt
 *   data/mapaches_posiciones.txt
 *
 * DIAGRAMAS A ENTREGAR (papel):
 *   - Diagrama de dominio (10%)
 *   - Diagrama de clases (15%)
 *   - Código (75%)
 *
 * CLASES SUGERIDAS:
 *   Mapache (rut, nombre, masa)
 *   Celda (fila, col, mapache)  // o usar Mapache[][] directo
 *   Mundo (tamano, celdas, métodos colocar/mover/buscar)
 *   Jugador (id 0 o 1)
 *   Juego (mundo, jugadores, turnoActual, lógica menú)
 *
 * Empieza por implementar Mundo (Ejercicio 16 ya tiene base similar).
 * Luego lectura archivos. Luego Juego con menú.
 */

public class Ejercicio28_PruebaMapaches {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO
