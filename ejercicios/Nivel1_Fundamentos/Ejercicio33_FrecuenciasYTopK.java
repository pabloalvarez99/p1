package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 33: HISTOGRAMA DE PALABRAS + TOP K
 * ============================================
 *
 * OBJETIVO: Dos arreglos paralelos (palabra, frecuencia). Buscar antes de insertar.
 *           Selección directa sin sort (top K).
 *
 * INSTRUCCIONES:
 * 1. Clase Histograma:
 *    - palabras: String[30]
 *    - frecs: int[30]
 *    - cantidad (int)
 *    - registrar(String p):
 *      * Si p ya existe → frecs[idx]++
 *      * Si no existe → agrega con freq 1 (si hay espacio)
 *      * 1 loop de búsqueda (extraer método buscar(String p) → int idx o -1)
 *    - frecuenciaDe(String p): retorna freq o 0 si no está
 *    - topK(int K): retorna String[] con las K palabras más frecuentes (orden desc)
 *      * Si cantidad < K, retorna arreglo de tamaño cantidad
 *      * Algoritmo: en cada iteración, recorrer y encontrar la mayor NO marcada,
 *        marcarla con un boolean[] usadas. NO ordenar el arreglo original.
 *      * Lleva 1 loop interno para encontrar el max (extraer método indiceMaximoLibre).
 *      * El método público tiene 1 loop de K iteraciones.
 *    - mostrar()
 *
 * 2. En el main:
 *    - Registrar: "java","python","java","go","python","java","rust","go","java"
 *      → java:4, python:2, go:2, rust:1
 *    - frecuenciaDe("java") → 4
 *    - frecuenciaDe("zig") → 0
 *    - topK(2) → ["java","python"] (python y go empatan; conserva primero por orden de aparición)
 *    - topK(10) → 4 elementos (java, python, go, rust)
 *
 * SALIDA ESPERADA:
 * java: 4
 * Top 2: java python
 * Top 10: java python go rust
 */

public class Ejercicio33_FrecuenciasYTopK {

    public static void main(String[] args) {
        // TODO
    }
}

class Histograma {
    // TODO: arreglos paralelos + cantidad

    // TODO: buscar(String) → int idx

    // TODO: registrar

    // TODO: frecuenciaDe

    // TODO: indiceMaximoLibre(boolean[] usadas)

    // TODO: topK

    // TODO: mostrar
}
