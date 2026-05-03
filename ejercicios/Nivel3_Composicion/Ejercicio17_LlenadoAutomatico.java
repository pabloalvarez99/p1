package Nivel3_Composicion;

/**
 * ============================================
 * EJERCICIO 17: LLENADO AUTOMATICO CON REGLAS (Inventario → Exposicion)
 * ============================================
 *
 * OBJETIVO: Patrón EXACTO de la Prueba 202610 P2.
 *           Exposicion recorre Inventario y se auto-llena con piezas que cumplen reglas.
 *
 * INSTRUCCIONES:
 * 1. Reusa o redefine Pieza/Carta/Comic (con codigo, valor, juego/rareza, editorial/edicion)
 *
 * 2. Inventario:
 *    - piezas: Pieza[100], cantidad (int)
 *    - agregar(Pieza p): rechaza duplicados por código (conserva primero)
 *    - obtenerEnPos(int i)
 *    - getCantidad()
 *
 * 3. Exposicion ABSTRACTA:
 *    - nombre, capacidadMax, valorMaxTotal
 *    - piezas: Pieza[5], cantidad, valorActual
 *    - aceptaPieza(Pieza p): ABSTRACTO
 *    - intentarAgregar(Pieza p):
 *      * cumple aceptaPieza, no duplicado en exposicion, cabe, no excede valor
 *      * retorna true/false
 *    - LLENAR_DESDE(Inventario inv):
 *      * 1 SOLO loop sobre inv. Por cada pieza, intentarAgregar.
 *      * Importante: NO break si una falla por valor (las siguientes pueden caber).
 *      * Sí break si capacidad llena.
 *    - mostrar()
 *
 * 4. Crear ExposicionTematica y ExposicionRareza (mismas reglas que prueba)
 *
 * 5. En el main:
 *    - Inventario con 6 piezas (las del enunciado original):
 *      Pikachu Pokemon r5 15000
 *      Batman DC ed1 30000
 *      Carta Debil Magic r1 500
 *      Comic Nuevo Marvel ed12 10000
 *      Dragon Rojo YuGiOh r4 25000
 *      Spider Marvel ed45 18000
 *    - ExposicionRareza min rareza 3 / min edicion 10, cap 5, valorMax 60000
 *    - llenarDesde(inv)
 *    - mostrar
 *
 * SALIDA ESPERADA:
 * Exposicion (?/5) valor: ?
 *  - Pikachu (rareza 5)
 *  - Comic Nuevo (ed 12)
 *  - Dragon Rojo (rareza 4)
 *  - Spider (ed 45)
 *  Total: 4 piezas, valor 68000? — OJO con el valorMax 60000!
 *  El comportamiento correcto: agrega Pikachu (15000), Comic Nuevo (25000 acum),
 *  Dragon Rojo (50000 acum), intenta Spider 18000 → 68000 EXCEDE → no entra.
 *  Resultado final: 3 piezas valor 50000.
 *  Verifica tu implementación.
 */

public class Ejercicio17_LlenadoAutomatico {

    public static void main(String[] args) {
        // TODO
    }
}

abstract class PiezaA {
    // TODO
}

class CartaA extends PiezaA {
    // TODO
}

class ComicA extends PiezaA {
    // TODO
}

class InventarioA {
    // TODO
}

abstract class ExposicionA {
    // TODO
}

class ExposicionTematicaA extends ExposicionA {
    // TODO
}

class ExposicionRarezaA extends ExposicionA {
    // TODO
}
