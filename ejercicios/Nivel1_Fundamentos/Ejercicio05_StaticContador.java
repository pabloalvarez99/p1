package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 05: ATRIBUTO STATIC (CONTADOR)
 * ============================================
 *
 * OBJETIVO: Diferencia entre atributo de instancia y atributo static.
 *           Sale en TODAS las pruebas (totalCreados, capacidadMax, etc).
 *
 * INSTRUCCIONES:
 * 1. Clase Auto con:
 *    - patente (String) [instancia, privado]
 *    - marca (String) [instancia, privado]
 *    - totalAutos (int) [STATIC, privado]
 *    - velocidadMaxGlobal (int) [STATIC, privado]
 *
 * 2. Implementar:
 *    - Constructor (patente, marca):
 *      * incrementa totalAutos
 *    - getters de instancia
 *    - static getTotalAutos(): retorna totalAutos
 *    - static setVelocidadMaxGlobal(int v): setea valor
 *    - static getVelocidadMaxGlobal()
 *    - toString(): "patente - marca [maxGlobal: X]"
 *
 * 3. En el main:
 *    - Crear 3 autos
 *    - Imprimir total (debe ser 3)
 *    - Setear velocidadMaxGlobal a 120
 *    - Imprimir cada auto (todos muestran maxGlobal: 120)
 *    - Cambiar a 80 y reimprimir auto 1 (ahora muestra 80)
 *
 * SALIDA ESPERADA:
 * Total autos creados: 3
 * AAA-111 - Toyota [maxGlobal: 120]
 * BBB-222 - Honda [maxGlobal: 120]
 * CCC-333 - Ford [maxGlobal: 120]
 * AAA-111 - Toyota [maxGlobal: 80]
 */

public class Ejercicio05_StaticContador {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO: clase Auto
class Auto {
    // TODO: atributos instancia

    // TODO: atributos static

    // TODO: constructor (incrementa contador)

    // TODO: getters instancia

    // TODO: métodos static (get/set)

    // TODO: toString
}
