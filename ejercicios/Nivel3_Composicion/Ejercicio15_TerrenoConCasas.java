package Nivel3_Composicion;

/**
 * ============================================
 * EJERCICIO 15: COMPOSICION 3 NIVELES (Terreno → Casa → Familia)
 * ============================================
 *
 * OBJETIVO: Tres niveles de composición. Patrón Gran Guerra completo.
 *           SIN nested loops: cada método delega al objeto interno.
 *
 * INSTRUCCIONES:
 * 1. Reusar Persona, Casa abstract, CasaNormal, CasaPrecaria del Ej. 14.
 *    (puedes copiarlas o importarlas si las pones en el mismo package)
 *
 * 2. Terreno:
 *    - nombre (String)
 *    - x, y (int)
 *    - tipoCultivo (String) — "Carne" o "Maíz"
 *    - carneEnBodega (int)
 *    - maizEnBodega (int)
 *    - casas: Casa[5]
 *    - cantidadCasas (int)
 *    - constructor (nombre, x, y, tipo, carne, maiz)
 *    - agregarCasa(Casa c)
 *    - oroTotalTerreno(): suma oroQueSeQuedaFamilia de cada casa (1 loop, delega)
 *    - tieneCasaNormalConMas3Personas(): true si alguna casa es Normal Y >3 personas
 *      (pista: usa instanceof aquí o agrega método esNormal() abstracto)
 *    - mostrar()
 *
 * 3. En el main:
 *    - Terreno "T1" (0,1) Carne 10000 4000
 *    - Agregar CasaPrecaria "C1" con 2 personas (oro 500, 500)
 *    - Agregar CasaNormal "C2" con 4 personas (oro 200, 300, 400, 500)
 *    - Imprimir oro total terreno
 *    - Imprimir si tiene casa normal con +3 personas
 *
 * SALIDA ESPERADA:
 * Terreno T1 oro total: 920.0
 * Tiene casa normal +3 personas? true
 */

public class Ejercicio15_TerrenoConCasas {

    public static void main(String[] args) {
        // TODO
    }
}

// Si no usaste el package anterior, copia aquí Persona/Casa/CasaNormal/CasaPrecaria
// (o agrega método abstracto esNormal() en Casa)

class Terreno {
    // TODO
}
