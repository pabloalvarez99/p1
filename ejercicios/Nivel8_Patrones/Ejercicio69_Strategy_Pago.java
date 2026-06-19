/*
 * Nivel 8 — Ejercicio 69: Strategy (medio de pago intercambiable)
 *
 * ENUNCIADO:
 *   EstrategiaPago.pagar(monto) con efectivo/tarjeta/transferencia. Tarjeta
 *   recarga 2%. SelectorPago.seleccionar(tipo). El cliente usa la interfaz.
 *
 * SALIDA ESPERADA (monto=5000):
 *   Efectivo: $5000.0
 *   Tarjeta: $5100.0
 *   Transferencia: $5000.0
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio69_Strategy_Pago.java && java Ejercicio69_Strategy_Pago
 */
public class Ejercicio69_Strategy_Pago {
    public static void main(String[] args) {
        double monto = 5000;
        System.out.println(SelectorPago.seleccionar("efectivo").pagar(monto));
        System.out.println(SelectorPago.seleccionar("tarjeta").pagar(monto));
        System.out.println(SelectorPago.seleccionar("transferencia").pagar(monto));
    }
}

interface EstrategiaPago {
    String pagar(double monto);
}

class PagoEfectivo implements EstrategiaPago {
    @Override public String pagar(double monto) { return "Efectivo: $" + monto; }
}

class PagoTarjeta implements EstrategiaPago {
    @Override public String pagar(double monto) { return "Tarjeta: $" + (monto * 1.02); }
}

class PagoTransferencia implements EstrategiaPago {
    @Override public String pagar(double monto) { return "Transferencia: $" + monto; }
}

class SelectorPago {
    public static EstrategiaPago seleccionar(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "tarjeta"       -> new PagoTarjeta();
            case "transferencia" -> new PagoTransferencia();
            default              -> new PagoEfectivo();
        };
    }
}
