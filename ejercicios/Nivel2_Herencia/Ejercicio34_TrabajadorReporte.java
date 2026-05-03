package Nivel2_Herencia;

/**
 * ============================================
 * EJERCICIO 34: TRABAJADOR ABSTRACTO + REPORTE POR TIPO
 * ============================================
 *
 * OBJETIVO: 3 subclases con cálculos distintos. Reporte agregado SIN instanceof.
 *           Cada subclase "sabe" su tipoNombre() y "sabe" calcular su impuesto.
 *
 * INSTRUCCIONES:
 * 1. Trabajador ABSTRACTA:
 *    - rut (String), nombre (String), sueldoBase (double)
 *    - constructor + getters
 *    - tipoNombre(): ABSTRACTO retorna "Planta"/"Contrata"/"Honorario"
 *    - impuesto(): ABSTRACTO retorna double
 *    - sueldoLiquido(): sueldoBase - impuesto()
 *    - toString(): "[tipo] rut nombre base=X impuesto=Y liquido=Z"
 *
 * 2. TrabajadorPlanta:
 *    - impuesto = sueldoBase * 0.15
 *
 * 3. TrabajadorContrata:
 *    - bonoExtra (double) en constructor
 *    - impuesto = sueldoBase * 0.10  (el bono NO afecta impuesto)
 *    - sueldoLiquido() ANULA: sueldoBase + bonoExtra - impuesto()
 *
 * 4. TrabajadorHonorario:
 *    - impuesto = sueldoBase * 0.13
 *    - sueldoLiquido = sueldoBase - impuesto (igual a default)
 *
 * 5. Empresa:
 *    - trabajadores: Trabajador[20]
 *    - cantidad (int)
 *    - constructor vacío
 *    - agregar(Trabajador t)
 *    - totalLiquido(): suma sueldoLiquido() de todos
 *    - totalLiquidoPorTipo(String tipo): suma solo si tipoNombre().equals(tipo)
 *      * NADA de instanceof. Polimorfismo puro.
 *    - mostrar()
 *
 * 6. En el main:
 *    - Empresa "TechCorp"
 *    - Agregar:
 *      Planta "1-1" "Ana" base 1000000
 *      Planta "2-2" "Pedro" base 800000
 *      Contrata "3-3" "Luis" base 600000 bono 200000
 *      Honorario "4-4" "Marta" base 1500000
 *    - Imprimir mostrar()
 *    - Imprimir totalLiquido()
 *    - Imprimir totalLiquidoPorTipo("Planta")
 *
 * SALIDA ESPERADA:
 * [Planta] 1-1 Ana base=1000000.0 impuesto=150000.0 liquido=850000.0
 * [Planta] 2-2 Pedro base=800000.0 impuesto=120000.0 liquido=680000.0
 * [Contrata] 3-3 Luis base=600000.0 impuesto=60000.0 liquido=740000.0
 * [Honorario] 4-4 Marta base=1500000.0 impuesto=195000.0 liquido=1305000.0
 * Total liquido: 3575000.0
 * Total Planta: 1530000.0
 */

public class Ejercicio34_TrabajadorReporte {

    public static void main(String[] args) {
        // TODO
    }
}

abstract class Trabajador {
    // TODO: atributos privados + getters

    // TODO: constructor

    // TODO: tipoNombre() abstracto

    // TODO: impuesto() abstracto

    // TODO: sueldoLiquido() default

    // TODO: toString()
}

class TrabajadorPlanta extends Trabajador {
    // TODO
}

class TrabajadorContrata extends Trabajador {
    // TODO: bonoExtra + override sueldoLiquido
}

class TrabajadorHonorario extends Trabajador {
    // TODO
}

class Empresa {
    // TODO: arreglo + cantidad + métodos
}
