package Nivel3_Composicion;

/**
 * ============================================
 * EJERCICIO 37: EDIFICIO → PISOS → DEPARTAMENTOS (composición de 3 niveles)
 * ============================================
 *
 * OBJETIVO: Tres niveles de objetos anidados. Consultas agregadas extraídas a métodos.
 *           SIN nested loops visibles.
 *
 * INSTRUCCIONES:
 * 1. Departamento:
 *    - numero (int), m2 (double), ocupado (boolean)
 *    - constructor + getters + setOcupado(boolean) + toString()
 *
 * 2. Piso:
 *    - numero (int)
 *    - depts: Departamento[8]
 *    - cantidad (int)
 *    - constructor (numero)
 *    - agregar(Departamento d): hasta 8
 *    - m2Total(): 1 loop
 *    - cantidadOcupados(): 1 loop
 *    - mostrar()
 *
 * 3. Edificio:
 *    - nombre (String)
 *    - pisos: Piso[10]
 *    - cantidad (int)
 *    - constructor (nombre)
 *    - agregarPiso(Piso p): hasta 10
 *    - m2TotalEdificio(): suma m2Total() de cada piso (1 loop, delegando)
 *    - totalDeptosOcupados(): suma cantidadOcupados() de cada piso
 *    - pisoMasOcupado(): retorna Piso con max cantidadOcupados (1 loop)
 *    - mostrar()
 *
 * 4. En el main:
 *    - Edificio "Torre Andes"
 *    - Piso 1: Dept 101 (50.0 ocupado), 102 (60.0 libre), 103 (55.5 ocupado)
 *    - Piso 2: Dept 201 (80.0 ocupado), 202 (75.0 ocupado)
 *    - Piso 3: Dept 301 (100.0 libre)
 *    - Imprimir m2TotalEdificio() → 420.5
 *    - Imprimir totalDeptosOcupados() → 4
 *    - Imprimir pisoMasOcupado().getNumero() → 2  (empata con piso 1: 2 ocupados; piso 2 también 2; PRIMERO encontrado)
 *      * Convención: en empate, retorna el primer piso encontrado.
 *
 *  Recálculo: Piso 1 ocupados = 2 (101, 103). Piso 2 ocupados = 2 (201, 202).
 *             pisoMasOcupado retorna piso 1 (primer hallazgo del max).
 *
 * SALIDA ESPERADA:
 * Edificio: Torre Andes
 * m2 total: 420.5
 * Deptos ocupados: 4
 * Piso mas ocupado: 1
 */

public class Ejercicio37_EdificioPisosDeptos {

    public static void main(String[] args) {
        // TODO
    }
}

class Departamento {
    // TODO
}

class Piso {
    // TODO
}

class Edificio {
    // TODO
}
