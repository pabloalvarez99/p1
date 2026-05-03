package Nivel4_Lectura_Archivos;

/**
 * ============================================
 * EJERCICIO 22: LEER ARCHIVO CON BLOQUES (formato Gran Guerra Terrenos+Casas)
 * ============================================
 *
 * OBJETIVO: Línea cabecera dice cuántas líneas hijas siguen. Loop anidado controlado.
 *
 * ARCHIVO: data/terrenos.txt
 *   Terreno X,x,y,tipo,carne,maiz,cantCasas
 *   Casa Y,tipo
 *   Casa Z,tipo
 *   Terreno W,...   <-- siguiente bloque
 *
 * INSTRUCCIONES:
 * 1. Casa abstract / CasaNormal / CasaPrecaria (de Nivel 3 Ej 14)
 *
 * 2. Terreno: nombre, x, y, tipoCultivo, carne, maiz, casas: Casa[5], cantCasas
 *    + agregarCasa() + getters
 *
 * 3. Método estático leerTerrenos(String ruta) retorna Terreno[]:
 *    - Loop EXTERNO mientras hasNextLine: lee cabecera → crea Terreno
 *    - Loop INTERNO desde 0 hasta cantCasas-1: lee línea, crea Casa, agrégala al terreno
 *    - Es un caso donde el "anidado" es OK: el interno depende del header.
 *      Alternativa más limpia: extrae método leerCasas(scanner, terreno, n).
 *
 * 4. En el main:
 *    - Leer "data/terrenos.txt"
 *    - Para cada terreno: imprimir nombre, posición, recursos, cant casas
 *
 * SALIDA ESPERADA:
 * Terreno 1 (0,1) Carne=10000 Maiz=4000 casas=2
 *  - Casa 1 [Precaria]
 *  - Casa 2 [Normal]
 * Terreno 2 (0,-1) Maiz=12000 Carne=3000 casas=2
 *  - Casa 1 [Normal]
 *  - Casa 2 [Precaria]
 */

public class Ejercicio22_LeerBloques {

    public static void main(String[] args) {
        // TODO
    }

    // TODO: leerTerrenos
    // TODO: leerCasas (extraído)
}

abstract class CasaB {
    // TODO
}

class CasaNormalB extends CasaB {
    // TODO
}

class CasaPrecariaB extends CasaB {
    // TODO
}

class TerrenoB {
    // TODO
}
