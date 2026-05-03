package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 02: CLASE PRODUCTO
 * ============================================
 *
 * OBJETIVO: Métodos con lógica y validaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Producto con atributos PRIVADOS:
 *    - codigo (String)
 *    - nombre (String)
 *    - precio (double)
 *    - stock (int)
 *
 * 2. Implementar:
 *    - Constructor con todos los parámetros
 *    - Getters
 *    - aplicarDescuento(double porcentaje):
 *      * Reduce el precio (ej 10% -> precio * 0.90)
 *      * Si porcentaje < 0 o > 100, no hace nada
 *    - aumentarStock(int cantidad):
 *      * Si cantidad <= 0, no hace nada
 *    - vender(int cantidad):
 *      * Reduce stock si hay suficiente
 *      * Retorna true si pudo, false si no
 *    - getValorInventario(): retorna precio * stock
 *    - toString()
 *
 * 3. En el main:
 *    - Crear "Laptop" precio 1000 stock 10
 *    - Aplicar descuento 15%
 *    - Vender 3 (debe ser true)
 *    - Vender 20 (debe ser false)
 *    - Mostrar valor inventario final
 *
 * SALIDA ESPERADA:
 * Laptop - $1000.0 - Stock: 10
 * Tras 15% desc: Laptop - $850.0 - Stock: 10
 * Venta 3: true
 * Stock: 7
 * Venta 20: false
 * Valor inventario: 5950.0
 */

public class Ejercicio02_Producto {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO: Crear clase Producto
class Producto {
    // TODO: atributos privados

    // TODO: constructor

    // TODO: getters

    // TODO: aplicarDescuento

    // TODO: aumentarStock

    // TODO: vender

    // TODO: getValorInventario

    // TODO: toString
}
