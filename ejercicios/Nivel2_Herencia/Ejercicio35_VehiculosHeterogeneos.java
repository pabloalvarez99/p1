package Nivel2_Herencia;

/**
 * ============================================
 * EJERCICIO 35: VEHICULOS POLIMORFICOS + TOP-N POR VALOR
 * ============================================
 *
 * OBJETIVO: Cada subclase calcula valorActual() distinto (depreciación).
 *           Concesionaria devuelve los N de mayor valor sin Arrays.sort.
 *
 * INSTRUCCIONES:
 * 1. Vehiculo ABSTRACTA:
 *    - patente (String), anioFabricacion (int), valorOriginal (double)
 *    - constructor + getters
 *    - tipoNombre(): ABSTRACTO
 *    - valorActual(int anioActual): ABSTRACTO
 *    - toString(): "[tipo] patente anio=X actual=Y"
 *
 * 2. Auto2:
 *    - depreciación 10% del original por año transcurrido
 *    - valorActual = max(0, valorOriginal - 0.10 * valorOriginal * (anioActual - anioFabricacion))
 *
 * 3. Camion:
 *    - capacidadToneladas (int) en constructor
 *    - depreciación 15% por año transcurrido
 *    - PLUS impuestoPeso = capacidadToneladas * 100000
 *    - valorActual = max(0, valorOriginal - 0.15 * valorOriginal * (anioActual - anioFabricacion)) - impuestoPeso
 *      * permitido que sea negativo si impuesto excede.
 *
 * 4. Moto:
 *    - depreciación 8% por año pero con piso = 30% de valorOriginal
 *    - valorActual = max(0.30 * valorOriginal, valorOriginal - 0.08 * valorOriginal * (anioActual - anioFabricacion))
 *
 * 5. Concesionaria:
 *    - vehiculos: Vehiculo[15], cantidad
 *    - agregar(Vehiculo v)
 *    - topN(int N, int anioActual): retorna Vehiculo[] de tamaño min(N, cantidad)
 *      * ALGORITMO: selección iterativa. boolean[] usados. K iteraciones, en cada
 *        una busca el de mayor valorActual no usado.
 *      * Extraer método indiceMaxValorLibre(boolean[] usados, int anioActual).
 *      * NO Arrays.sort, NO ArrayList.
 *
 * 6. En el main:
 *    - Concesionaria con:
 *      Auto2 "AAA111" 2020 valor 10000000
 *      Camion "BBB222" 2018 valor 30000000 capacidad 20
 *      Moto "CCC333" 2022 valor 4000000
 *      Auto2 "DDD444" 2015 valor 8000000
 *    - anioActual = 2026
 *    - Imprimir topN(2, 2026) → Camion (más valioso pese a impuesto), luego Auto2 AAA111
 *
 *  Cálculos esperados (anioActual=2026):
 *    AAA111: 10000000 - 0.10*10000000*6 = 10000000 - 6000000 = 4000000
 *    BBB222: 30000000 - 0.15*30000000*8 = 30000000 - 36000000 = -6000000 - 2000000(imp) = -8000000
 *      → top NO incluye BBB222 si su valor es el menor; AAA111(4M) > DDD444(2.2M = 8M-0.10*8M*11=8M-8.8M=0; min 0)
 *    DDD444: max(0, 8000000 - 0.10*8000000*11) = max(0, -800000) = 0
 *    CCC333: max(0.30*4M=1.2M, 4M - 0.08*4M*4) = max(1200000, 4000000 - 1280000) = max(1.2M, 2.72M) = 2720000
 *
 *    Orden esperado top 2 desc: AAA111 (4000000.0) → CCC333 (2720000.0)
 *
 * SALIDA ESPERADA:
 * Top 2:
 * [Auto2] AAA111 anio=2020 actual=4000000.0
 * [Moto] CCC333 anio=2022 actual=2720000.0
 */

public class Ejercicio35_VehiculosHeterogeneos {

    public static void main(String[] args) {
        // TODO
    }
}

abstract class Vehiculo {
    // TODO
}

class Auto2 extends Vehiculo {
    // TODO
}

class Camion extends Vehiculo {
    // TODO: capacidadToneladas
}

class Moto extends Vehiculo {
    // TODO
}

class Concesionaria {
    // TODO
}
