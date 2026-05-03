package Nivel4_Lectura_Archivos;

/**
 * ============================================
 * EJERCICIO 23: LEER 3 ARCHIVOS RELACIONADOS (formato Cursos/Notas Prueba1R)
 * ============================================
 *
 * OBJETIVO: Lee 3 archivos. Conecta personas-cursos-notas por código.
 *
 * ARCHIVOS:
 *   data/personas.txt   -> nombre,matricula
 *   data/cursos.txt     -> nombre,codigo,clasesRealizadas
 *   data/estados_finales.txt -> matricula,codigoCurso,promedio,clasesAsistidas
 *
 * INSTRUCCIONES:
 * 1. PersonaC: nombre (String), matricula (int)
 * 2. CursoC: nombre, codigo (String), clasesRealizadas (int)
 *           Internamente arreglo de inscripciones (matricula, promedio, asist)
 * 3. Inscripcion: matricula (int), codigoCurso (String), promedio (double), asistencia (int)
 *
 * 4. Tres métodos estáticos:
 *    leerPersonas(ruta) → PersonaC[]
 *    leerCursos(ruta) → CursoC[]
 *    leerEstados(ruta) → Inscripcion[]
 *
 * 5. En el main:
 *    - Leer las 3
 *    - Imprimir contadores
 *    - Imprimir promedio general por persona (recorre inscripciones, suma y promedia)
 *
 * SALIDA ESPERADA:
 * Personas: 4
 * Cursos: 3
 * Inscripciones: 5
 * persona1 promedio: 3.2
 * persona2 promedio: 6.6
 * persona3 promedio: 5.5
 * persona4 promedio: -- (sin cursos)
 */

public class Ejercicio23_LeerMultiArchivo {

    public static void main(String[] args) {
        // TODO
    }

    // TODO: 3 métodos lectura
}

class PersonaC {
    // TODO
}

class CursoC {
    // TODO
}

class Inscripcion {
    // TODO
}
