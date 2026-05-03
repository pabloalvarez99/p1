package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 32: INSERTAR ORDENADO + BUSQUEDA BINARIA
 * ============================================
 *
 * OBJETIVO: Mantener arreglo ordenado en cada inserción. Buscar con O(log n).
 *           Manipulación fina de índices en arreglo fijo.
 *
 * INSTRUCCIONES:
 * 1. Clase ListaOrdenada:
 *    - datos: int[20]
 *    - cantidad (int)
 *    - constructor vacío
 *    - insertar(int v):
 *      * Si lleno → retorna false
 *      * Encuentra posición de inserción (primer índice donde datos[i] >= v)
 *      * Desplaza elementos a la derecha desde el final hasta esa posición
 *      * Inserta v en pos
 *      * Incrementa cantidad
 *      * Retorna true
 *      * 2 loops separados (buscar pos; desplazar). NO nested.
 *    - busquedaBinaria(int v): retorna índice o -1
 *      * lo, hi clásicos. while (lo <= hi).
 *    - mostrar()
 *
 * 2. En el main:
 *    - Insertar en este ORDEN: 30, 10, 50, 20, 40, 25
 *    - mostrar() → 10 20 25 30 40 50
 *    - busquedaBinaria(25) → 2
 *    - busquedaBinaria(99) → -1
 *    - busquedaBinaria(10) → 0
 *
 * SALIDA ESPERADA:
 * Lista: 10 20 25 30 40 50
 * Buscar 25: idx 2
 * Buscar 99: idx -1
 * Buscar 10: idx 0
 */

public class Ejercicio32_OrdenadoYBinaria {

    public static void main(String[] args) {
        // TODO: insertar 6 valores en orden indicado
        // TODO: mostrar y buscar
    }
}

class ListaOrdenada {
    // TODO: arreglo + cantidad

    // TODO: insertar (busca pos, desplaza, asigna)

    // TODO: busquedaBinaria

    // TODO: mostrar
}
