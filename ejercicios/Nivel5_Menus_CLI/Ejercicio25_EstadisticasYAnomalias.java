package Nivel5_Menus_CLI;

/**
 * ============================================
 * EJERCICIO 25: ESTADISTICAS Y ANOMALIAS (replica Prueba1R)
 * ============================================
 *
 * OBJETIVO: Reportes complejos. Salida formato exacto.
 *           Lee 3 archivos del Ejercicio 23, presenta menú.
 *
 * INSTRUCCIONES:
 * Reusar PersonaC, CursoC, Inscripcion del Ej 23.
 *
 * 1. Sistema:
 *    - personas: PersonaC[]
 *    - cursos: CursoC[]
 *    - inscripciones: Inscripcion[]
 *    - constructor recibe los 3
 *
 * 2. Métodos:
 *    estadisticasPorCursos():
 *      Para cada curso: prom (de las inscripciones de ese curso) y prom%asist
 *      "AAA : Curso1 : prom=4.333 prom%asist=50.0"
 *      Si curso sin estudiantes: "CCC : Curso3 : Sin estudiantes"
 *
 *    estadisticasPorPersonas():
 *      Para cada persona: prom y prom%asist (de sus inscripciones)
 *      "1: persona1: prom=3.2 prom%asist=23.125"
 *      Si sin cursos: "Sin cursos"
 *
 *    estadisticasPersona(int matricula):
 *      Encuentra persona, lista sus cursos con nota/asist/%asist y promedio general
 *
 *    estadisticasCurso(String codigo):
 *      Encuentra curso, lista nómina con nota/asist/%asist y promedio del curso
 *
 *    detectarAnomalias():
 *      Personas sin cursos
 *      Cursos sin personas
 *      Personas con promedio < 4
 *
 * 3. Menú:
 *    1. Estadisticas por cursos
 *    2. Estadisticas por personas
 *    3. Estadisticas por persona (pide matricula)
 *    4. Estadisticas por curso (pide codigo)
 *    5. Detectar anomalias
 *    0. Salir
 *
 * REVISA EL EJEMPLO DE EJECUCIÓN del Prueba1R.pdf — debe coincidir EXACTO.
 *
 * REGLA: Sin loops anidados. Si un cálculo necesita "para cada curso, recorrer
 *        inscripciones", extrae método promedioCurso(codigo) que tenga 1 loop.
 */

public class Ejercicio25_EstadisticasYAnomalias {

    public static void main(String[] args) {
        // TODO: leer archivos
        // TODO: crear Sistema
        // TODO: loop menú
    }
}

class Sistema {
    // TODO
}
