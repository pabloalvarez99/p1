package Nivel5_Menus_CLI;

import java.util.Scanner;

/**
 * ============================================
 * EJERCICIO 24: MENU BASICO CON SWITCH
 * ============================================
 *
 * OBJETIVO: Patrón menú while + switch que sale en TODAS las pruebas P2.
 *
 * INSTRUCCIONES:
 * 1. Clase Producto: codigo, nombre, precio + getters + toString
 *
 * 2. Clase Tienda:
 *    - productos: Producto[20], cantidad
 *    - agregar(Producto p)
 *    - mostrar()
 *    - buscar(String cod): retorna Producto o null
 *
 * 3. Método estático mostrarMenu() imprime opciones.
 *
 * 4. En el main:
 *    - Crear tienda con 2 productos iniciales
 *    - Loop while(true):
 *      mostrarMenu
 *      leer opción
 *      switch:
 *        1 → mostrar inventario
 *        2 → pedir codigo, nombre, precio. Crear y agregar.
 *        3 → pedir codigo, buscar y mostrar (o "no encontrado")
 *        0 → break, terminar
 *      default → "opción inválida"
 *
 * MENU:
 * 1. Mostrar inventario
 * 2. Agregar producto
 * 3. Buscar por codigo
 * 0. Salir
 *
 * EJECUCION INTERACTIVA. Pruébalo con varias opciones.
 */

public class Ejercicio24_MenuBasico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // TODO: tienda inicial

        while (true) {
            // TODO: mostrarMenu
            // TODO: leer opcion
            // TODO: switch
            // TODO: salir con break si opcion == 0
        }
    }

    static void mostrarMenu() {
        // TODO
    }
}

class ProductoM {
    // TODO
}

class Tienda {
    // TODO
}
