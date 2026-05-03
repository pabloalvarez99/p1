package Nivel4_Lectura_Archivos;

import java.io.FileNotFoundException;

/**
 * ============================================
 * EJERCICIO 41: HEADER N + BLOQUES CON HEADER ANIDADO (categoría → items)
 * ============================================
 *
 * OBJETIVO: Lectura jerárquica. Header dice CUANTAS categorías. Cada categoría
 *           tiene su propio header con CUANTOS items siguen.
 *
 * ARCHIVO: data/catalogo.txt
 *   Línea 1: N (número de categorías)
 *   Por cada categoría:
 *     Línea: nombreCategoria
 *     Línea: M (cantidad items en esta cat)
 *     M líneas: codigo;nombre;precio
 *
 * Ejemplo (3 cats):
 *   3
 *   Electronica
 *   2
 *   EL001;Notebook;850000
 *   EL002;Mouse;15000
 *   Hogar
 *   3
 *   HG001;Lampara;25000
 *   ...
 *
 * INSTRUCCIONES:
 * 1. ItemCat:
 *    - codigo (String), nombre (String), precio (double)
 *    - constructor + getters + toString
 *
 * 2. Categoria:
 *    - nombre (String)
 *    - items: ItemCat[20]
 *    - cantidad (int)
 *    - constructor (nombre)
 *    - agregar(ItemCat i)
 *    - cantidadItems()
 *    - precioPromedio()
 *    - itemMasCaro(): retorna ItemCat o null si vacío
 *    - mostrar()
 *
 * 3. Catalogo:
 *    - cats: Categoria[10]
 *    - cantidad (int)
 *    - agregar(Categoria c)
 *    - cantidadCategorias()
 *    - cantidadItemsTotal(): suma cantidad por cat
 *    - mostrar()
 *
 * 4. Main static:
 *    leerCatalogo(String ruta): retorna Catalogo
 *      - Scanner.nextInt() / nextLine() ojo con consumir saltos de línea
 *      - Para cada cat: lee nombre, M, M líneas split ";"
 *      - 1 método auxiliar leerCategoria(Scanner sc) → Categoria
 *      - leerCatalogo NO tiene loop anidado: tiene 1 loop sobre cats que llama leerCategoria
 *      - leerCategoria tiene 1 loop sobre items
 *
 * 5. En el main:
 *    - Leer data/catalogo.txt
 *    - Imprimir cantidadCategorias() → 3
 *    - Imprimir cantidadItemsTotal() → 6
 *    - Imprimir mostrar()
 *    - Para cada categoría: imprimir itemMasCaro()
 *
 * SALIDA ESPERADA:
 * Categorias: 3
 * Items totales: 6
 * Electronica:
 *  - EL001 Notebook 850000.0
 *  - EL002 Mouse 15000.0
 * Hogar:
 *  - HG001 Lampara 25000.0
 *  - HG002 Mesa 120000.0
 *  - HG003 Sofa 380000.0
 *  Libros:
 *  - LB001 POO Java 35000.0
 * Mas caro Electronica: EL001 Notebook 850000.0
 * Mas caro Hogar: HG003 Sofa 380000.0
 * Mas caro Libros: LB001 POO Java 35000.0
 */

public class Ejercicio41_BloquesAnidados {

    public static void main(String[] args) throws FileNotFoundException {
        // TODO
    }

    // TODO: leerCatalogo(String ruta)

    // TODO: leerCategoria(Scanner sc)
}

class ItemCat {
    // TODO
}

class Categoria {
    // TODO
}

class Catalogo {
    // TODO
}
