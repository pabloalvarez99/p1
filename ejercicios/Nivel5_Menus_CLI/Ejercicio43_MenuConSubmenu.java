package Nivel5_Menus_CLI;

import java.util.Scanner;

/**
 * ============================================
 * EJERCICIO 43: MENU PRINCIPAL CON SUBMENU ANIDADO
 * ============================================
 *
 * OBJETIVO: 2 niveles de menú. Mantener estado entre operaciones. Volver al
 *           menú anterior con opción "0".
 *
 * INSTRUCCIONES:
 * 1. ProductoG: codigo, nombre, stock (int), precio (double).
 *    + getters + setStock(int) + setPrecio(double) + toString()
 *
 * 2. Bodega:
 *    - productos: ProductoG[30], cantidad
 *    - agregar(ProductoG p): NO duplicado por codigo. Retorna boolean.
 *    - buscar(String codigo): ProductoG o null
 *    - eliminar(String codigo): boolean (mover izquierda)
 *    - mostrar()
 *
 * 3. MENU:
 *    Principal:
 *       1. Gestionar productos
 *       2. Reportes
 *       3. Salir
 *
 *    Submenu Productos:
 *       1. Agregar
 *       2. Eliminar
 *       3. Listar
 *       0. Volver
 *
 *    Submenu Reportes:
 *       1. Total productos
 *       2. Valor total inventario (sum stock*precio)
 *       3. Producto más caro
 *       0. Volver
 *
 * 4. Estructura main:
 *    - while (op != 3) { mostrar principal, leer op, switch }
 *    - métodos static menuProductos(Scanner, Bodega) y menuReportes(Scanner, Bodega)
 *      que tienen su propio while hasta op == 0.
 *    - Reusar leerEnteroEnRango / leerStringNoVacio (puedes reescribirlos compactos)
 *
 * 5. Carga inicial (semilla):
 *    P001 Manzana stock 100 precio 500
 *    P002 Pan stock 50 precio 800
 *    P003 Leche stock 30 precio 1200
 *
 *  Caso de prueba sugerido (no obligatorio que tu salida calce al char):
 *    Productos → Agregar P004 "Cafe" stock 20 precio 3500
 *    Productos → Eliminar P002
 *    Productos → Listar
 *    Productos → Volver
 *    Reportes → Total productos (3)
 *    Reportes → Valor total (100*500 + 30*1200 + 20*3500 = 50000+36000+70000 = 156000)
 *    Reportes → Mas caro (Cafe 3500)
 *    Reportes → Volver
 *    Salir
 *
 * SALIDA: tipo conversación, libre.
 */

public class Ejercicio43_MenuConSubmenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // TODO: bodega + semilla
        // TODO: loop principal
    }

    // TODO: menuProductos(Scanner, Bodega)

    // TODO: menuReportes(Scanner, Bodega)

    // TODO: leerEnteroEnRango / leerStringNoVacio
}

class ProductoG {
    // TODO
}

class Bodega {
    // TODO
}
