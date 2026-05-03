package Nivel2_Herencia;

/**
 * ============================================
 * EJERCICIO 09: HERENCIA SIMPLE (clase abstracta)
 * ============================================
 *
 * OBJETIVO: Primer contacto con abstract + override + super().
 *
 * INSTRUCCIONES:
 * 1. Clase ABSTRACTA Animal con atributos PROTECTED:
 *    - nombre (String)
 *    - edad (int)
 *
 *    Constructor (nombre, edad).
 *    Métodos:
 *    - getters
 *    - hacerSonido(): ABSTRACTO
 *    - toString(): "nombre (edad años)"
 *
 * 2. Clase Perro extends Animal:
 *    - constructor llama super(nombre, edad)
 *    - hacerSonido(): retorna "Guau!"
 *
 * 3. Clase Gato extends Animal:
 *    - hacerSonido(): retorna "Miau!"
 *
 * 4. Clase Vaca extends Animal:
 *    - hacerSonido(): retorna "Muu!"
 *
 * 5. En el main:
 *    - Animal[3] mezclados (perro, gato, vaca)
 *    - Loop: imprimir cada uno + su sonido
 *
 * SALIDA ESPERADA:
 * Firulais (5 anios) dice: Guau!
 * Misu (3 anios) dice: Miau!
 * Lola (8 anios) dice: Muu!
 */

public class Ejercicio09_HerenciaSimple {

    public static void main(String[] args) {
        // TODO: crear Animal[3], cargar perro/gato/vaca
        // TODO: loop e imprimir
    }
}

// TODO: clase abstracta Animal
abstract class Animal {
    // TODO
}

// TODO: clase Perro
class Perro extends Animal {
    // TODO
}

// TODO: clase Gato
class Gato extends Animal {
    // TODO
}

// TODO: clase Vaca
class Vaca extends Animal {
    // TODO
}
