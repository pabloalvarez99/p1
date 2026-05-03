package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 31: MATRIZ 2D + ESTADISTICAS POR FILA/COLUMNA
 * ============================================
 *
 * OBJETIVO: Manipular matriz int[N][N] con métodos que NO sean dobles for visibles.
 *           Practica delegar el for interno a un método auxiliar.
 *
 * INSTRUCCIONES:
 * 1. Clase Matriz:
 *    - tamano (int)
 *    - datos: int[][]    // tamano x tamano
 *    - constructor (int tamano): inicializa datos en 0
 *    - set(int f, int c, int v): asigna celda (sin validar bordes para simplificar)
 *    - get(int f, int c)
 *    - sumaFila(int f): 1 loop sobre columnas
 *    - sumaColumna(int c): 1 loop sobre filas
 *    - filaMaxima(): retorna índice de la fila cuya suma es mayor
 *      * 1 loop externo que llama a sumaFila(i). NO nested.
 *    - contarMayoresA(int umbral): total de celdas > umbral
 *      * Método auxiliar contarFilaMayoresA(int f, int umbral) (1 loop)
 *      * Otro loop afuera que suma. NO nested visible.
 *    - mostrar(): imprime fila por fila usando StringBuilder o String concat.
 *      * Aquí sí debe haber un for de filas que llama a un método imprimirFila(int f)
 *
 * 2. En el main:
 *    - Matriz 4x4 con valores:
 *        1  2  3  4
 *        5  6  7  8
 *       10 20 30 40
 *        0  0  1  1
 *    - Imprimir suma fila 2 (índice 2) → 100
 *    - Imprimir suma columna 1 → 28
 *    - Imprimir filaMaxima() → 2
 *    - Imprimir contarMayoresA(5) → 7  (6,7,8,10,20,30,40)
 *    - mostrar()
 *
 * SALIDA ESPERADA:
 * Suma fila 2: 100
 * Suma col 1: 28
 * Fila max: 2
 * Mayores a 5: 7
 * 1 2 3 4
 * 5 6 7 8
 * 10 20 30 40
 * 0 0 1 1
 */

public class Ejercicio31_MatrizCalor {

    public static void main(String[] args) {
        // TODO: construir matriz 4x4 con valores indicados
        // TODO: imprimir consultas
        // TODO: mostrar()
    }
}

class Matriz {
    // TODO: atributos privados

    // TODO: constructor

    // TODO: set / get

    // TODO: sumaFila / sumaColumna

    // TODO: filaMaxima (1 loop + sumaFila)

    // TODO: contarFilaMayoresA + contarMayoresA

    // TODO: imprimirFila + mostrar
}
