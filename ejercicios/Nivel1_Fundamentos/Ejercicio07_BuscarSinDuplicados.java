package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 07: BUSQUEDA + DUPLICADOS (sin nested loops)
 * ============================================
 *
 * OBJETIVO: Patrón "buscar por código" + "rechazar duplicados conservando primero".
 *           ESTÁ EN TODAS LAS PRUEBAS RECIENTES.
 *
 * REGLA DURA: NO loops anidados. Si necesitas dos, EXTRAE método.
 *
 * INSTRUCCIONES:
 * 1. Reusar Producto del Ejercicio 02 (o redefinir simple aquí: codigo, nombre).
 *
 * 2. Clase Inventario:
 *    - productos: arreglo Producto[100]
 *    - cantidad: int
 *    - existeCodigo(String cod): retorna true si ya hay uno con ese código
 *      * 1 SOLO loop, return temprano
 *    - agregar(Producto p):
 *      * Si NO existe el código y hay espacio, lo agrega
 *      * Retorna true/false
 *      * NO debe tener loop anidado (delega a existeCodigo)
 *    - buscar(String cod): retorna Producto o null. 1 loop.
 *    - getCantidad()
 *    - mostrar()
 *
 * 3. En el main:
 *    - Crear inventario
 *    - Agregar P01, P02, P03
 *    - Intentar agregar P02 de nuevo (debe fallar)
 *    - Mostrar cantidad (3)
 *    - Buscar P02 (devuelve referencia)
 *    - Buscar P99 (null)
 *
 * SALIDA ESPERADA:
 * Agregar P01: true
 * Agregar P02: true
 * Agregar P03: true
 * Agregar P02 de nuevo: false
 * Cantidad: 3
 * Buscar P02: P02 - Manzana
 * Buscar P99: null
 */

public class Ejercicio07_BuscarSinDuplicados {

    public static void main(String[] args) {
        // TODO
    }
}

class ProductoBasico {
    private String codigo, nombre;
    public ProductoBasico(String c, String n) { codigo = c; nombre = n; }
    public String getCodigo() { return codigo; }
    public String toString() { return codigo + " - " + nombre; }
}

// TODO: clase Inventario sin loops anidados
class Inventario {
    // TODO: arreglo y cantidad

    // TODO: existeCodigo (1 loop)

    // TODO: agregar (delega a existeCodigo)

    // TODO: buscar

    // TODO: getCantidad

    // TODO: mostrar
}
