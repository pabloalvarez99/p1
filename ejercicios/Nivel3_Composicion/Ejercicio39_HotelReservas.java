package Nivel3_Composicion;

/**
 * ============================================
 * EJERCICIO 39: HOTEL CON RESERVAS POR RANGO DE FECHAS
 * ============================================
 *
 * OBJETIVO: Habitación tiene N reservas. Validar disponibilidad por rango (overlap).
 *           Usa Fecha del Ejercicio 04 + checks de solapamiento.
 *
 * INSTRUCCIONES:
 * 1. FechaH (anio, mes, dia):
 *    - constructor + getters + toString "anio-mes-dia"
 *    - antesDe(FechaH f): true si this < f
 *    - despuesDe(FechaH f): true si this > f
 *    - igualA(FechaH f)
 *    - menorOIgual(FechaH f), mayorOIgual(FechaH f)
 *    * Implementa SIN convertir a long. Compara anio, luego mes, luego dia.
 *
 * 2. Reserva:
 *    - codigo (String), inicio (FechaH), fin (FechaH), huesped (String)
 *    - constructor + getters
 *    - cubre(FechaH f): inicio <= f <= fin
 *    - solapaCon(Reserva r): NO ((this.fin < r.inicio) OR (this.inicio > r.fin))
 *      * Equivalente: this.inicio <= r.fin AND this.fin >= r.inicio
 *    - toString(): "codigo huesped [inicio - fin]"
 *
 * 3. Habitacion:
 *    - numero (int), tarifa (double)
 *    - reservas: Reserva[15]
 *    - cantidad (int)
 *    - constructor + getters
 *    - intentarReservar(Reserva r):
 *      * Si capacidad llena → false
 *      * Si solapa con cualquier existente → false (extraer método haySolape(Reserva r))
 *      * Si OK, agregar. Retorna true.
 *    - reservaEn(FechaH f): retorna primera Reserva que cubra f, o null
 *    - mostrar()
 *
 * 4. Hotel:
 *    - nombre (String)
 *    - habitaciones: Habitacion[20]
 *    - cantidad (int)
 *    - constructor (nombre)
 *    - agregar(Habitacion h)
 *    - habitacionLibreEn(FechaH f):
 *      * 1 loop. Para cada habitacion, si reservaEn(f) == null → retorna esa Habitacion.
 *      * Si ninguna libre, retorna null.
 *    - cantidadOcupadasEn(FechaH f): cuántas habitaciones tienen reserva activa
 *    - mostrar()
 *
 * 5. En el main:
 *    - Hotel "Pacifico"
 *    - 3 habitaciones: H101 tarifa 50000, H102 tarifa 80000, H103 tarifa 30000
 *    - Reservas:
 *      H101: R1 "Ana" 2026-01-10 a 2026-01-15
 *      H101: R2 "Luis" 2026-01-14 a 2026-01-20  → debe FALLAR (solapa)
 *      H101: R3 "Pedro" 2026-01-16 a 2026-01-20 → OK (no solapa con R1)
 *      H102: R4 "Marta" 2026-01-12 a 2026-01-18
 *      H103: sin reservas
 *    - habitacionLibreEn(2026-01-13) → H103 (H101 ocupada por Ana, H102 por Marta)
 *    - cantidadOcupadasEn(2026-01-13) → 2
 *    - cantidadOcupadasEn(2026-01-19) → 1  (solo H101 con Pedro 16-20)
 *
 * SALIDA ESPERADA:
 * Reservar R2: false
 * Reservar R3: true
 * Libre 2026-1-13: H103
 * Ocupadas 2026-1-13: 2
 * Ocupadas 2026-1-19: 1
 */

public class Ejercicio39_HotelReservas {

    public static void main(String[] args) {
        // TODO
    }
}

class FechaH {
    // TODO
}

class Reserva {
    // TODO
}

class Habitacion {
    // TODO
}

class Hotel {
    // TODO
}
