package Nivel4_Lectura_Archivos;

import java.io.FileNotFoundException;

/**
 * ============================================
 * EJERCICIO 42: TRES ARCHIVOS RELACIONADOS (autores ←→ libros ←→ prestamos)
 * ============================================
 *
 * OBJETIVO: Join transitivo entre 3 archivos. Resolver referencia por código.
 *           Patrón típico de la prueba real.
 *
 * ARCHIVOS:
 *   data/autores.txt    → idAutor;nombre
 *   data/libros.txt     → codigo;titulo;idAutor
 *   data/prestamos.txt  → codigoLibro;codigoPersona;fecha (yyyy-mm-dd)
 *
 * INSTRUCCIONES:
 * 1. Autor:
 *    - id (String), nombre (String)
 *    - libros: LibroP[20]   // referencias
 *    - cantidad (int)
 *    - agregarLibro(LibroP l)
 *    - cantidadPrestamosTotales(): suma de l.cantidadPrestamos para cada libro
 *    - toString()
 *
 * 2. LibroP:
 *    - codigo (String), titulo (String), idAutor (String)
 *    - autor (Autor) — referencia resuelta luego de cargar
 *    - prestamos: PrestamoR[30]
 *    - cantidad (int)
 *    - setAutor(Autor a)
 *    - agregarPrestamo(PrestamoR p)
 *    - cantidadPrestamos()
 *    - toString()
 *
 * 3. PrestamoR:
 *    - codigoLibro, codigoPersona, fecha (String)  // fecha como String para simplificar
 *    - constructor + getters + toString
 *
 * 4. Main static:
 *    leerAutores(String ruta): Autor[]
 *    leerLibros(String ruta): LibroP[]
 *    leerPrestamos(String ruta): PrestamoR[]
 *    buscarAutor(Autor[] autores, String id): retorna Autor o null
 *    buscarLibro(LibroP[] libros, String cod): retorna LibroP o null
 *
 *    enlazar(Autor[] autores, LibroP[] libros, PrestamoR[] prestamos):
 *      * Para cada libro: busca autor, setAutor, autor.agregarLibro(libro)
 *      * Para cada prestamo: busca libro, libro.agregarPrestamo(prestamo)
 *      * 2 loops separados, NO nested visible (los buscar están extraídos)
 *
 * 5. En el main:
 *    - Leer 3 archivos
 *    - Enlazar
 *    - Imprimir: por cada autor, su nombre y cantidadPrestamosTotales()
 *
 * Datos provistos:
 *   Autores: A01 Borges, A02 Cortazar, A03 Allende, A04 Bolano
 *   Libros:  L001 Ficciones A01, L002 Rayuela A02, L003 Casa Espiritus A03,
 *            L004 Detectives Salvajes A04, L005 Aleph A01
 *   Prestamos: L001x2, L002x1, L005x1, L003x1
 *
 * SALIDA ESPERADA:
 * A01 Borges prestamos: 3   (L001=2 + L005=1)
 * A02 Cortazar prestamos: 1
 * A03 Allende prestamos: 1
 * A04 Bolano prestamos: 0
 */

public class Ejercicio42_TresArchivosJoin {

    public static void main(String[] args) throws FileNotFoundException {
        // TODO
    }

    // TODO: leerAutores
    // TODO: leerLibros
    // TODO: leerPrestamos
    // TODO: buscarAutor / buscarLibro
    // TODO: enlazar
}

class Autor {
    // TODO
}

class LibroP {
    // TODO
}

class PrestamoR {
    // TODO
}
