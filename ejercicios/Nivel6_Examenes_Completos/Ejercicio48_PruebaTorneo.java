package Nivel6_Examenes_Completos;

/**
 * ============================================
 * EJERCICIO 48: PRUEBA — TORNEO DE FUTBOL (equipos, partidos, tabla)
 * ============================================
 *
 * OBJETIVO: Acumular estadísticas por equipo a partir de partidos. Ordenar
 *           tabla sin Arrays.sort: selección directa.
 *
 * MODELO:
 *   Equipo: codigo, nombre
 *     - pj, pg, pe, pp (partidos jugados/ganados/empatados/perdidos)
 *     - gf, gc (goles a favor / en contra)
 *     - puntos: pg*3 + pe*1
 *     - diferencia: gf - gc
 *     - registrarPartido(int gf, int gc): actualiza todos los contadores
 *     - toString(): tabla resumida
 *
 *   Partido: codigo, codigoLocal, codigoVisita, golesLocal, golesVisita
 *     - getters
 *
 *   Torneo:
 *     - equipos: Equipo[20], cantidadEq
 *     - partidos: Partido[60], cantidadP
 *     - cargarEquipos(String ruta), cargarPartidos(String ruta)
 *     - aplicarPartidos(): por cada partido, busca equipos local/visita, llama
 *       registrarPartido en ambos. (1 loop, sin nested visible)
 *     - buscarEquipo(String codigo): Equipo o null
 *     - tablaPosiciones(): retorna Equipo[] en orden por puntos desc, luego diferencia desc.
 *       Algoritmo: selección iterativa con boolean[] usados. Extraer indiceMejorLibre.
 *     - mostrarTabla()
 *
 * MENU:
 *   1. Cargar partidos (re-aplicar)
 *   2. Mostrar tabla
 *   3. Mostrar partidos jugados
 *   4. Estadísticas equipo X (input código)
 *   5. Salir
 *
 * ARCHIVOS:
 *   data/equipos.txt   → codigo;nombre
 *   data/partidos.txt  → codigo;codLocal;codVisita;golesLocal;golesVisita
 *
 * Partidos provistos (4 equipos round robin parcial):
 *   M01: E01 3-1 E02
 *   M02: E03 0-0 E04
 *   M03: E01 2-2 E03
 *   M04: E02 1-0 E04
 *   M05: E01 4-0 E04
 *   M06: E02 0-2 E03
 *
 *  Tabla calculada esperada (puntos desc, dif desc, gf desc):
 *    E01 (Aguilas):  3+1+3 = 7  pj 3 gf 9 gc 3 dif +6
 *    E03 (Lobos):    1+1+3 = 5  pj 3 gf 4 gc 2 dif +2
 *    E02 (Tigres):   0+3+0 = 3  pj 3 gf 4 gc 5 dif -1
 *    E04 (Toros):    1+0+0 = 1  pj 3 gf 0 gc 7 dif -7
 *
 * RESTRICCIONES:
 *   - Arreglos fijos
 *   - Sin nested loops visibles
 *   - Sin Arrays.sort
 *   - Polimorfismo no aplica fuerte aquí — foco es composición + estadísticas
 *
 * SALIDA TABLA:
 * Pos Equipo   PJ PG PE PP GF GC DIF PTS
 * 1   Aguilas  3  2  1  0  9  3  +6  7
 * 2   Lobos    3  1  2  0  4  2  +2  5
 * 3   Tigres   3  1  0  2  4  5  -1  3
 * 4   Toros    3  0  1  2  0  7  -7  1
 */

public class Ejercicio48_PruebaTorneo {

    public static void main(String[] args) {
        // TODO: cargar
        // TODO: aplicar partidos
        // TODO: menu
    }
}

// TODO: Equipo
// TODO: Partido
// TODO: Torneo (fachada con menú)
