package Nivel4_Lectura_Archivos;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * ============================================
 * EJERCICIO 19: LEER CSV SIMPLE
 * ============================================
 *
 * OBJETIVO: Lectura básica con Scanner + split.
 *
 * ARCHIVO: data/productos.txt (formato: codigo;nombre;precio;stock)
 *
 * INSTRUCCIONES:
 * 1. Clase Producto: codigo, nombre, precio (double), stock (int)
 *    + constructor + getters + toString
 *
 * 2. Método estático leerProductos(String ruta) en Main:
 *    - Abre File con Scanner (try/catch FileNotFoundException)
 *    - Crea arreglo Producto[100], cantidad
 *    - Mientras hasNextLine: leer línea, split por ";"
 *    - Crear Producto y agregar al arreglo
 *    - Cierra scanner
 *    - Retorna arreglo (o int[] {cantidad} via campo público — más fácil
 *      retornar Producto[] del tamaño exacto creando un new Producto[cantidad]
 *      al final y copiando)
 *
 * 3. En el main:
 *    - Leer "data/productos.txt" (4 productos)
 *    - Imprimir cada uno
 *
 * SALIDA ESPERADA:
 * P001 - Manzana - $500.0 - Stock: 100
 * P002 - Pera - $700.0 - Stock: 50
 * P003 - Platano - $300.0 - Stock: 200
 * P004 - Naranja - $450.0 - Stock: 80
 *
 * EJECUCION:
 * cd ejercicios
 * javac Nivel4_Lectura_Archivos/Ejercicio19_LeerCSVSimple.java
 * java Nivel4_Lectura_Archivos.Ejercicio19_LeerCSVSimple
 */

public class Ejercicio19_LeerCSVSimple {

    public static void main(String[] args) {
        // TODO: leer y mostrar
    }

    // TODO: método estático leerProductos
}

class ProductoCSV {
    // TODO
}
