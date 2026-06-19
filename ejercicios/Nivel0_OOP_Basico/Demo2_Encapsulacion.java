/*
 * Nivel 0 — Demo 2: Encapsulación
 *
 * CONCEPTO: los atributos son private; el mundo exterior solo cambia el estado
 *   por métodos que VALIDAN. Así el objeto nunca queda en estado inválido.
 *
 * SALIDA ESPERADA:
 *   Rechazado: 2000.0
 *   Cuenta de Ana
 *   Saldo: 1200.0
 *
 * COMPILAR/CORRER:
 *   javac Demo2_Encapsulacion.java && java Demo2_Encapsulacion
 */
public class Demo2_Encapsulacion {
    public static void main(String[] args) {
        CuentaBancaria c = new CuentaBancaria("Ana", 1000);
        c.depositar(500);     // 1500
        c.retirar(2000);      // rechazado (no hay fondos)
        c.retirar(300);       // 1200
        System.out.println(c);
        System.out.println("Saldo: " + c.getSaldo());
    }
}

class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if (monto <= 0) return;            // validación
        saldo += monto;
    }

    public void retirar(double monto) {
        if (monto <= 0 || monto > saldo) { // validación: no sobregiro
            System.out.println("Rechazado: " + monto);
            return;
        }
        saldo -= monto;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return "Cuenta de " + titular;
    }
}
