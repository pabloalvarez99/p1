package Nivel2_Herencia;

/**
 * ============================================
 * EJERCICIO 13: DOS JERARQUIAS QUE INTERACTUAN (formato Coleccionista)
 * ============================================
 *
 * OBJETIVO: Pieza tiene jerarquía. Exposicion también. Polimorfismo en AMBOS lados.
 *           Replica la estructura completa de la prueba 202610.
 *
 * INSTRUCCIONES:
 * 1. Pieza3 abstracta (codigo, valor) + Carta3(juego, rareza), Comic3(editorial, edicion)
 *    - Constructor + getters
 *
 * 2. Exposicion ABSTRACTA:
 *    - nombre (String)
 *    - capacidadMax (int)
 *    - valorMaxTotal (double)
 *    - piezas: Pieza3[5]
 *    - cantidad (int), valorActual (double)
 *    - constructor (nombre, capMax, valorMax)
 *    - aceptaPieza(Pieza3 p): ABSTRACTO. Cada hija decide.
 *    - intentarAgregar(Pieza3 p):
 *      * Verifica: aceptaPieza(p), espacio, no excede valorMax
 *      * Si OK, agrega y actualiza valorActual
 *      * Retorna true/false
 *    - mostrar()
 *
 * 3. ExposicionTematica extends Exposicion:
 *    - palabraClaveJuego (String), editorialBuscada (String)
 *    - aceptaPieza(Pieza3 p):
 *      * Si Carta3: juego contiene palabraClave
 *      * Si Comic3: editorial igual
 *      * USA: p instanceof Carta3 — esto SÍ está permitido aquí porque la
 *        decisión depende del filtro, no del tipo. Alternativa más limpia:
 *        método doble despacho. Para esta práctica, instanceof OK en ESTE punto.
 *
 *    NOTA: La versión más limpia mete la lógica en la propia Pieza
 *          (ver Ejercicio 12). Aquí practicamos al revés para que veas ambas.
 *
 * 4. ExposicionRareza extends Exposicion:
 *    - rarezaMin (int), edicionMin (int)
 *    - aceptaPieza igual idea
 *
 * 5. En el main:
 *    - Crear 4 piezas (mix cartas y cómics)
 *    - ExposicionTematica "Marvel Show" cap 5 valorMax 100000 palabra "Marvel"
 *    - intentarAgregar las 4 piezas, imprimir resultados
 *    - mostrar() la exposición
 *
 * SALIDA ESPERADA (depende de tus piezas, ejemplo):
 * Agregar C001: false
 * Agregar CM001: false
 * Agregar C002: false
 * Agregar CM002: true
 * Exposicion 'Marvel Show' (1/5) valor: 18000.0
 *  - CM002
 */

public class Ejercicio13_DosJerarquias {

    public static void main(String[] args) {
        // TODO
    }
}

abstract class Pieza3 {
    // TODO
}

class Carta3 extends Pieza3 {
    // TODO
}

class Comic3 extends Pieza3 {
    // TODO
}

abstract class Exposicion {
    // TODO
}

class ExposicionTematica extends Exposicion {
    // TODO
}

class ExposicionRareza extends Exposicion {
    // TODO
}
