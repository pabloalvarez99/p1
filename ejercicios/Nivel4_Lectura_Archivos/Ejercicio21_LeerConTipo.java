package Nivel4_Lectura_Archivos;

/**
 * ============================================
 * EJERCICIO 21: LEER ARCHIVO CON TIPO POLIMORFICO (CARTA/COMIC)
 * ============================================
 *
 * OBJETIVO: Primer campo indica el tipo. Switch / if instancia clase correcta.
 *           Patrón EXACTO Prueba 202610. Además, descarta duplicados conservando primero.
 *
 * ARCHIVO: data/piezas.txt
 *   CARTA;codigo;nombre;anio;valor;juego;rareza
 *   COMIC;codigo;nombre;anio;valor;editorial;numeroEdicion
 *
 *   El archivo tiene una pieza con código duplicado al final → debe descartarse.
 *
 * INSTRUCCIONES:
 * 1. Reusar Pieza/Carta/Comic del Nivel 2 Ejercicio 10. (Copia las clases aquí
 *    o haz importes — es más rápido copiarlas para que el archivo sea autocontenido).
 *
 * 2. Inventario fijo Pieza[100] con agregar() que rechaza duplicados (Ej 07).
 *
 * 3. Método estático leerPiezas(String ruta, Inventario inv):
 *    - Loop por línea
 *    - split por ";"
 *    - Switch sobre tokens[0]:
 *      * "CARTA" → new Carta(...)
 *      * "COMIC" → new Comic(...)
 *    - inv.agregar(p)
 *
 * 4. En el main:
 *    - Leer
 *    - Mostrar inventario (debe tener 6, NO 7)
 *
 * SALIDA ESPERADA:
 * Cantidad: 6
 * (lista las 6 piezas, sin el duplicado de Pikachu)
 */

public class Ejercicio21_LeerConTipo {

    public static void main(String[] args) {
        // TODO
    }

    // TODO: leerPiezas
}

abstract class PiezaL {
    // TODO
}

class CartaL extends PiezaL {
    // TODO
}

class ComicL extends PiezaL {
    // TODO
}

class InventarioL {
    // TODO
}
