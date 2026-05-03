package Nivel5_Menus_CLI;

import java.util.Scanner;

/**
 * ============================================
 * EJERCICIO 26: VALIDACION ENTRADA USUARIO
 * ============================================
 *
 * OBJETIVO: Pedir datos repetidamente hasta válidos. Sin crashear.
 *
 * INSTRUCCIONES:
 * 1. Métodos auxiliares static en Main:
 *
 *    leerEnteroEnRango(Scanner sc, String prompt, int min, int max):
 *      Pide número, valida que sea int y esté en [min, max].
 *      Repite hasta válido. Retorna int.
 *      Tip: usa sc.hasNextInt() antes de nextInt(). Si no, sc.next() para descartar.
 *
 *    leerStringNoVacio(Scanner sc, String prompt):
 *      Pide string. Si está vacío, repite. Retorna string.
 *
 *    confirmar(Scanner sc, String prompt):
 *      Imprime prompt + "(S/N): ", lee. Acepta s/S/n/N.
 *      Retorna boolean.
 *
 * 2. En el main:
 *    - Pedir edad (rango 1-120)
 *    - Pedir nombre (no vacío)
 *    - Confirmar "¿Guardar datos?"
 *    - Imprimir resultado
 *
 * EJECUCION:
 * Edad (1-120): abc
 * Invalido. Edad (1-120): 200
 * Invalido. Edad (1-120): 25
 * Nombre:
 * Invalido. Nombre: Pedro
 * Guardar datos? (S/N): x
 * Invalido. (S/N): s
 * Guardado: Pedro, 25 anios
 */

public class Ejercicio26_ValidacionEntrada {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // TODO
    }

    static int leerEnteroEnRango(Scanner sc, String prompt, int min, int max) {
        // TODO
        return 0;
    }

    static String leerStringNoVacio(Scanner sc, String prompt) {
        // TODO
        return "";
    }

    static boolean confirmar(Scanner sc, String prompt) {
        // TODO
        return false;
    }
}
