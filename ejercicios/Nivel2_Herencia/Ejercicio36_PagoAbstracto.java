package Nivel2_Herencia;

/**
 * ============================================
 * EJERCICIO 36: PAGO ABSTRACTO + BOLETA AGREGANDO HETEROGENEOS
 * ============================================
 *
 * OBJETIVO: Pago abstracto. Boleta acumula múltiples Pagos de tipos distintos.
 *           Reporte de neto, comisiones y desglose por tipo SIN instanceof.
 *
 * INSTRUCCIONES:
 * 1. Pago ABSTRACTA:
 *    - monto (double)
 *    - constructor + getMonto
 *    - tipoNombre(): ABSTRACTO
 *    - comision(): ABSTRACTO retorna double
 *    - neto(): monto - comision()
 *    - toString(): "[tipo] monto=X comision=Y neto=Z"
 *
 * 2. PagoEfectivo:
 *    - comision = 0
 *
 * 3. PagoTarjeta:
 *    - porcentajeComision (double) en constructor (ej: 0.03 = 3%)
 *    - comision = monto * porcentajeComision
 *
 * 4. PagoTransferencia:
 *    - cargoFijo (double) en constructor
 *    - comision = cargoFijo (independiente del monto)
 *
 * 5. Boleta:
 *    - id (String)
 *    - pagos: Pago[10]
 *    - cantidad (int)
 *    - constructor (id)
 *    - agregar(Pago p): hasta 10
 *    - totalBruto(): suma de monto
 *    - totalComisiones(): suma de comision()
 *    - totalNeto(): suma de neto()
 *    - totalNetoPorTipo(String tipo): solo si tipoNombre().equals(tipo)
 *    - mostrarDesglose()
 *
 * 6. En el main:
 *    - Boleta "B001"
 *    - Agregar:
 *      Efectivo 10000
 *      Tarjeta 50000 con 3% (0.03)
 *      Transferencia 20000 cargo 500
 *      Tarjeta 30000 con 2% (0.02)
 *    - Imprimir desglose
 *    - Imprimir totalBruto, totalComisiones, totalNeto
 *    - Imprimir totalNetoPorTipo("Tarjeta")
 *
 * Cálculos:
 *   Efectivo:    bruto 10000 com 0      neto 10000
 *   Tarjeta1:    bruto 50000 com 1500   neto 48500
 *   Transferencia bruto 20000 com 500    neto 19500
 *   Tarjeta2:    bruto 30000 com 600    neto 29400
 *   Total bruto: 110000
 *   Total comision: 2600
 *   Total neto: 107400
 *   Total neto Tarjeta: 48500 + 29400 = 77900
 *
 * SALIDA ESPERADA:
 * Boleta B001:
 * [Efectivo] monto=10000.0 comision=0.0 neto=10000.0
 * [Tarjeta] monto=50000.0 comision=1500.0 neto=48500.0
 * [Transferencia] monto=20000.0 comision=500.0 neto=19500.0
 * [Tarjeta] monto=30000.0 comision=600.0 neto=29400.0
 * Bruto: 110000.0
 * Comisiones: 2600.0
 * Neto: 107400.0
 * Neto Tarjeta: 77900.0
 */

public class Ejercicio36_PagoAbstracto {

    public static void main(String[] args) {
        // TODO
    }
}

abstract class Pago {
    // TODO
}

class PagoEfectivo extends Pago {
    // TODO
}

class PagoTarjeta extends Pago {
    // TODO: porcentajeComision
}

class PagoTransferencia extends Pago {
    // TODO: cargoFijo
}

class Boleta {
    // TODO
}
