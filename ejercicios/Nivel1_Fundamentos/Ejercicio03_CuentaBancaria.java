package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 03: CUENTA BANCARIA
 * ============================================
 *
 * OBJETIVO: Estado mutable, validaciones, métodos que devuelven boolean.
 *
 * INSTRUCCIONES:
 * 1. Clase CuentaBancaria con atributos PRIVADOS:
 *    - numero (String)
 *    - titular (String)
 *    - saldo (double)
 *
 * 2. Implementar:
 *    - Constructor (numero, titular). Saldo inicia en 0.
 *    - getters
 *    - depositar(double monto):
 *      * Si monto > 0, suma a saldo
 *      * Retorna true si depositó, false si no
 *    - retirar(double monto):
 *      * Si monto > 0 y saldo >= monto, descuenta
 *      * Retorna true/false
 *    - transferir(CuentaBancaria destino, double monto):
 *      * Si this puede retirar Y destino no es null, hacer ambos
 *      * Retorna true/false
 *    - toString(): "numero - titular: $saldo"
 *
 * 3. En el main:
 *    - Crear cuenta "C001" para "Ana", depositar 50000
 *    - Crear cuenta "C002" para "Beto"
 *    - Transferir 20000 de Ana a Beto
 *    - Intentar retirar 100000 de Beto (debe fallar)
 *    - Imprimir ambas cuentas
 *
 * SALIDA ESPERADA:
 * C001 - Ana: $50000.0
 * Transferencia: true
 * Retiro 100000 Beto: false
 * C001 - Ana: $30000.0
 * C002 - Beto: $20000.0
 */

public class Ejercicio03_CuentaBancaria {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO: Crear clase CuentaBancaria
class CuentaBancaria {
    // TODO
}
