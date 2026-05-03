package Nivel6_Examenes_Completos;

/**
 * ============================================
 * EJERCICIO 27: PRUEBA REAL — COLECCIONISTA Y EXPOSICIONES
 * ============================================
 *
 * FUENTE: Prueba_1_POO_202610 P2.pdf (la más reciente)
 *
 * OBJETIVO: Resolver una prueba REAL de principio a fin. 3-4 horas cronómetro.
 *
 * ENUNCIADO RESUMIDO:
 * Coleccionista administra Cartas y Cómics. Organiza Exposiciones.
 *
 * PIEZAS:
 *   Comunes: codigo (único), nombre, anio, valor (USD)
 *   Carta: + juego, rareza
 *   Comic: + editorial, numeroEdicion
 *
 * INVENTARIO:
 *   Carga inicial desde data/piezas.txt
 *   Máx 100 ítems, sin duplicados (conserva primero)
 *
 * EXPOSICIONES:
 *   - nombre, capacidad max (≤ 5), valor max total
 *   - Tipos:
 *     * Tematica (palabraClaveJuego, editorial)
 *     * Rareza (rarezaMin, edicionMin)
 *   - Llenado AUTO recorriendo inventario en orden
 *   - Misma pieza puede estar en varias exposiciones
 *   - Pieza no entra si: no la acepta el filtro, ya está, sin espacio,
 *     o supera valorMax. Si supera valor, sigue intentando con las próximas.
 *
 * MENU:
 *   1. Mostrar todas las piezas del inventario
 *   2. Crear exposicion tematica
 *   3. Crear exposicion de rareza
 *   4. Mostrar todas las exposiciones y sus piezas
 *   5. Buscar pieza por codigo (mostrar exposiciones donde aparece)
 *   6. Salir
 *
 * RESTRICCIONES:
 *   - Arreglos fijos (NO ArrayList)
 *   - Sin nested loops — extrae métodos
 *   - Cada tipo de pieza "sabe" si puede entrar
 *   - Atributos privados
 *
 * DISTRIBUCION DE PUNTOS:
 *   Modelo dominio (papel, dibújalo): 10%
 *   Modelado POO (clases): 55%
 *   Lectura archivo: 15%
 *   Funcionalidades menú: 30%
 *
 * ARCHIVOS PROVISTOS:
 *   data/piezas.txt
 *
 * ESTRATEGIA SUGERIDA (orden):
 *   1. Diagrama dominio en papel (5 min)
 *   2. Diagrama clases (10 min)
 *   3. Esqueletos clases vacías
 *   4. Pieza, Carta, Comic con constructores y toString
 *   5. Inventario con agregar (sin duplicados) + mostrar + buscar
 *   6. Lectura archivo
 *   7. Exposicion abstracta + intentarAgregar
 *   8. ExposicionTematica + ExposicionRareza con aceptaPieza
 *   9. llenarDesdeInventario en Exposicion
 *  10. Coleccionista (fachada) con menú
 *
 * Si te trabas: revisa Ejercicios 10, 12, 13, 17, 21, 24 que tienen las piezas separadas.
 */

public class Ejercicio27_PruebaColeccionista {

    public static void main(String[] args) {
        // TODO: leer piezas
        // TODO: crear coleccionista
        // TODO: menu loop
    }
}

// TODO: Pieza abstract
// TODO: Carta
// TODO: Comic
// TODO: Inventario
// TODO: Exposicion abstract
// TODO: ExposicionTematica
// TODO: ExposicionRareza
// TODO: Coleccionista (fachada con menú)
