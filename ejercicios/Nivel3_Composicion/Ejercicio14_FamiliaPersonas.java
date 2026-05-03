package Nivel3_Composicion;

/**
 * ============================================
 * EJERCICIO 14: COMPOSICION (Casa → Familia → Personas)
 * ============================================
 *
 * OBJETIVO: Objeto contiene arreglo de objetos. Replica patrón Gran Guerra.
 *
 * INSTRUCCIONES:
 * 1. Persona:
 *    - nombre, apellido, etnia (String)
 *    - oro (int)
 *    - constructor + getters + toString "nombre apellido [etnia] oro"
 *
 * 2. Casa ABSTRACTA:
 *    - nombre (String)
 *    - personas: Persona[10]
 *    - cantidad (int)
 *    - constructor (nombre)
 *    - agregarPersona(Persona p)
 *    - getCantidad()
 *    - oroTotal(): suma oro de todas (1 loop)
 *    - porcentajeOroQueDejan(): ABSTRACTO retorna double (ej 0.30 = 30%)
 *    - oroQueSeQuedaFamilia(): oroTotal() * porcentajeOroQueDejan()
 *    - mostrar()
 *
 * 3. CasaNormal extends Casa: porcentaje 0.30
 * 4. CasaPrecaria extends Casa: porcentaje 0.50
 *
 * 5. En el main:
 *    - CasaNormal "Casa A":
 *      Pedro Soto Han 1000
 *      Luis Soto Han 800
 *    - CasaPrecaria "Casa B":
 *      Ana Vega Hui 600
 *      Eva Vega Hui 400
 *    - Mostrar oro total y oro que se quedan cada casa
 *
 * SALIDA ESPERADA:
 * Casa A oro total: 1800 oro familia: 540.0
 * Casa B oro total: 1000 oro familia: 500.0
 */

public class Ejercicio14_FamiliaPersonas {

    public static void main(String[] args) {
        // TODO
    }
}

class Persona {
    // TODO
}

abstract class Casa {
    // TODO
}

class CasaNormal extends Casa {
    // TODO
}

class CasaPrecaria extends Casa {
    // TODO
}
