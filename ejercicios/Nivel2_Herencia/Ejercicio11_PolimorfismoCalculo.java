package Nivel2_Herencia;

/**
 * ============================================
 * EJERCICIO 11: POLIMORFISMO EN CALCULO
 * ============================================
 *
 * OBJETIVO: Cada subclase calcula DISTINTO. Padre delega a hija.
 *           Sale en pruebas (sueldo empleado, valor consulta, precio item).
 *
 * INSTRUCCIONES:
 * 1. Clase ABSTRACTA Empleado:
 *    - rut (String), nombre (String)
 *    - constructor + getters
 *    - calcularSueldo(): ABSTRACTO retorna double
 *    - toString(): "rut nombre: $sueldo" usa calcularSueldo()
 *
 * 2. Clase Asalariado extends Empleado:
 *    - sueldoBase (double)
 *    - calcularSueldo(): retorna sueldoBase
 *
 * 3. Clase PorHora extends Empleado:
 *    - horas (int), valorHora (double)
 *    - calcularSueldo(): horas * valorHora
 *
 * 4. Clase Comisionista extends Empleado:
 *    - sueldoBase (double), ventas (double), porcentajeComision (double)
 *    - calcularSueldo(): sueldoBase + ventas * porcentajeComision / 100
 *
 * 5. En el main:
 *    - Empleado[3]:
 *      - Asalariado "11" "Ana" 800000
 *      - PorHora "22" "Beto" 80 6000
 *      - Comisionista "33" "Cris" 300000 5000000 5
 *    - Imprimir cada uno
 *    - Sumar TODOS los sueldos (1 loop, llama calcularSueldo())
 *    - Imprimir total
 *
 * SALIDA ESPERADA:
 * 11 Ana: $800000.0
 * 22 Beto: $480000.0
 * 33 Cris: $550000.0
 * Total nomina: $1830000.0
 */

public class Ejercicio11_PolimorfismoCalculo {

    public static void main(String[] args) {
        // TODO
    }
}

abstract class Empleado {
    // TODO
}

class Asalariado extends Empleado {
    // TODO
}

class PorHora extends Empleado {
    // TODO
}

class Comisionista extends Empleado {
    // TODO
}
