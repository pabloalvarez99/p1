package Nivel6_Examenes_Completos;

/**
 * ============================================
 * EJERCICIO 47: PRUEBA — ZOOLOGICO (animales, recintos, alimentación)
 * ============================================
 *
 * OBJETIVO: Composición + jerarquía + cálculo agregado por dieta.
 *
 * ENUNCIADO:
 *   El zoológico tiene Recintos. Cada recinto aloja Animales.
 *   Cada animal pertenece a una dieta distinta y se alimenta con cantidades
 *   y alimentos diferentes.
 *
 * MODELO:
 *   Recinto: codigo, nombre, capacidadMax (int)
 *     - animales: Animal[10]
 *     - cantidad
 *     - intentarAlojar(Animal a):
 *         * NO sobrepasar capacidad
 *         * Validar compatibilidad: NO mezclar Carnivoro con otros
 *           (regla simple: si recinto tiene un Carnivoro, no admite Herbivoro/Omnivoro,
 *            y viceversa)
 *         * Cada Animal "sabe" si es compatible con un set actual: extraer al recinto
 *           el método tieneCarnivoro() / tieneNoCarnivoro() y usar polimorfismo
 *           via método abstracto en Animal: esCarnivoro() abstracto.
 *     - kgComidaTotalDiaria(): suma a.consumoDiario() de cada animal
 *
 *   Animal ABSTRACTA: codigo, nombre, pesoKg
 *     - tipoNombre() ABSTRACTO: "Carnivoro"/"Herbivoro"/"Omnivoro"
 *     - esCarnivoro() ABSTRACTO
 *     - consumoDiario() ABSTRACTO retorna kg/día
 *         * Carnivoro: 5% del peso
 *         * Herbivoro: 10% del peso
 *         * Omnivoro:  7% del peso
 *
 *   Carnivoro / Herbivoro / Omnivoro extends Animal
 *
 *   Zoo:
 *     - recintos: Recinto[10]
 *     - cargar archivos data/recintos.txt y data/animales.txt
 *     - kgTotalZooDiario(): suma kgComidaTotalDiaria de cada recinto
 *     - cantidadAnimalesPorTipo(String tipo): polimórfico, sin instanceof
 *
 * MENU:
 *   1. Listar recintos con sus animales
 *   2. Total kg comida diaria zoo
 *   3. Cantidad animales por dieta (input dieta)
 *   4. Intentar alojar nuevo animal en recinto (input)
 *   5. Salir
 *
 * ARCHIVOS:
 *   data/recintos.txt   → codigo;nombre;capacidad
 *   data/animales.txt   → codigo;nombre;dieta(CARNIVORO/HERBIVORO/OMNIVORO);pesoKg;codRecinto
 *      Al cargar, intentarAlojar en el recinto correspondiente. Si rechaza → reportar.
 *
 * RESTRICCIONES:
 *   - Arreglos fijos
 *   - Sin nested loops visibles
 *   - Sin instanceof en Recinto: usa esCarnivoro() abstracto
 *   - Cada subclase Animal sabe su consumo
 *
 * ESTRATEGIA:
 *   Animal abstracto + 3 subclases
 *   Recinto con intentarAlojar (extraer tieneCarnivoro/tieneNoCarnivoro)
 *   Lectura archivos
 *   Menú
 */

public class Ejercicio47_PruebaZoologico {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO: Animal abstract
// TODO: Carnivoro / Herbivoro / Omnivoro
// TODO: Recinto
// TODO: Zoo (fachada)
