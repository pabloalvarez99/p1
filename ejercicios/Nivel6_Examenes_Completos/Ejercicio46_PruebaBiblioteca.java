package Nivel6_Examenes_Completos;

/**
 * ============================================
 * EJERCICIO 46: PRUEBA — BIBLIOTECA (socios, libros, préstamos, multas)
 * ============================================
 *
 * OBJETIVO: Sistema completo tipo prueba real. 3-4 horas.
 *
 * ENUNCIADO:
 *   La biblioteca administra Socios, Libros y Préstamos.
 *   Cada préstamo tiene fecha inicio y fecha devolución pactada.
 *   Si la fecha real de devolución supera la pactada → MULTA.
 *
 * MODELO:
 *   Socio: codigo, nombre, fechaInscripcion (Fecha)
 *
 *   Libro ABSTRACTO: codigo, titulo, autor
 *     LibroNovela:    diasMaxPrestamo = 14, multaDiariaCLP = 200
 *     LibroTecnico:   diasMaxPrestamo = 7,  multaDiariaCLP = 500
 *     LibroReferencia: NO se presta a domicilio
 *       * intentarPrestar() de la biblioteca debe rechazar este tipo
 *       * cada Libro "sabe" si es prestable: prestable() abstracto retorna boolean
 *
 *   Prestamo: codigo, socio (Socio), libro (Libro), fechaInicio (Fecha),
 *             fechaDevolucionPactada (Fecha), fechaDevolucionReal (Fecha o null)
 *     - estaActivo(): fechaDevolucionReal == null
 *     - diasAtraso(): si activo o si real <= pactada → 0; si no, diferencia
 *     - multa(): diasAtraso * libro.getMultaDiariaCLP() (override por subclase)
 *
 *   Biblioteca:
 *     - socios[50], libros[80], prestamos[100]
 *     - cargar archivos data/socios.txt, data/libros_bib.txt, data/prestamos_bib.txt
 *     - intentarPrestar(codSocio, codLibro, fechaInicio, diasPactados):
 *         valida socio existe, libro existe y prestable(), libro NO prestado activo,
 *         crea Prestamo con codigo nuevo. Retorna boolean.
 *     - registrarDevolucion(codPrestamo, fechaReal): set fechaReal
 *     - prestamosActivosDe(codSocio): cuántos
 *     - totalMultas(): suma multa() de todos los prestamos cerrados
 *
 *   Fecha: anio, mes, dia + comparaciones + diferenciaEnDias(otra)
 *     * Para diferenciaEnDias usa aproximación simple: anio*365 + mes*30 + dia
 *       (suficiente para esta práctica, no necesita ser exacto calendario)
 *
 * MENU:
 *   1. Listar socios
 *   2. Listar libros (con disponibilidad)
 *   3. Realizar préstamo
 *   4. Registrar devolución
 *   5. Ver préstamos activos por socio
 *   6. Ver total multas (sobre devueltos con atraso)
 *   7. Salir
 *
 * RESTRICCIONES (igual que pruebas reales):
 *   - Arreglos fijos
 *   - Sin nested loops visibles
 *   - Polimorfismo "sabe-si-puede" (prestable())
 *   - Cada subclase de Libro decide su multa (multaDiaria)
 *   - Atributos privados
 *
 * ARCHIVOS:
 *   data/socios.txt          → codigo;nombre;fechaInscripcion(yyyy-mm-dd)
 *   data/libros_bib.txt      → codigo;titulo;autor;tipo (NOVELA/TECNICO/REFERENCIA)
 *   data/prestamos_bib.txt   → codigo;codSocio;codLibro;inicio;devolucionPactada
 *     (sin fecha real → leer 5 columnas; fechaReal queda null inicialmente)
 *
 * ESTRATEGIA:
 *   1. Fecha (copiar Ej04 o Ej18)
 *   2. Libro abstracto + 3 subclases
 *   3. Prestamo con multa()
 *   4. Lecturas
 *   5. Biblioteca con intentarPrestar y registrarDevolucion
 *   6. Menú
 *
 *   Si te trabas: Ejercicios 18 (Roles+Fechas), 23 (multi-archivo), 27 (Coleccionista)
 */

public class Ejercicio46_PruebaBiblioteca {

    public static void main(String[] args) {
        // TODO: cargar archivos
        // TODO: menu
    }
}

// TODO: Fecha
// TODO: Socio
// TODO: Libro abstract
// TODO: LibroNovela
// TODO: LibroTecnico
// TODO: LibroReferencia
// TODO: Prestamo
// TODO: Biblioteca (fachada con menú)
