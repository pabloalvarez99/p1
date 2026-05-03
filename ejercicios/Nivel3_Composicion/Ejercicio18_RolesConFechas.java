package Nivel3_Composicion;

/**
 * ============================================
 * EJERCICIO 18: ROLES CON FECHAS (patrón UCN Personas-Roles)
 * ============================================
 *
 * OBJETIVO: Persona tiene N roles con rango de fechas. Consultas por fecha.
 *
 * INSTRUCCIONES:
 * 1. Fecha (anio, mes, dia): igualA, antesDe, despuesDe, estaEnRango, toString
 *    (puedes copiar del Ejercicio 04)
 *
 * 2. Unidad: codigo (String), nombre (String) + getters + toString
 *
 * 3. Rol ABSTRACTA:
 *    - fechaInicio, fechaFin (Fecha)
 *    - unidad (Unidad)
 *    - constructor + getters
 *    - tipoNombre(): ABSTRACTO retorna "Estudiante" / "Profesor" / "Funcionario"
 *    - estaActivoEn(Fecha f): f en rango [inicio, fin]
 *    - toString(): "tipo en unidad [inicio - fin]"
 *
 * 4. RolEstudiante, RolProfesor, RolFuncionario extends Rol
 *    (cada uno solo override tipoNombre)
 *
 * 5. Persona:
 *    - rut, nombre
 *    - roles: Rol[10], cantidadRoles
 *    - constructor + getters
 *    - agregarRol(Rol r)
 *    - rolActivoEn(Fecha f): retorna PRIMER rol activo o null (1 loop, return early)
 *    - cantRolesEn(Fecha f): cuántos roles activos en esa fecha (1 loop)
 *
 * 6. En el main:
 *    - Persona "11" "Ana"
 *    - Agregar:
 *      RolEstudiante en CarreraICCI desde 2020-3-1 hasta 2025-12-15
 *      RolFuncionario en EscuelaIng desde 2024-1-1 hasta 2026-12-31
 *    - Consultar:
 *      rolActivoEn 2023-6-1 → Estudiante
 *      rolActivoEn 2026-3-1 → Funcionario (estudiante ya terminó)
 *      cantRolesEn 2024-6-1 → 2 (ambos activos)
 *
 * SALIDA ESPERADA:
 * En 2023-6-1: Estudiante en CarreraICCI [2020-3-1 - 2025-12-15]
 * En 2026-3-1: Funcionario en EscuelaIng [2024-1-1 - 2026-12-31]
 * Roles en 2024-6-1: 2
 */

public class Ejercicio18_RolesConFechas {

    public static void main(String[] args) {
        // TODO
    }
}

class Fecha {
    // TODO
}

class Unidad {
    // TODO
}

abstract class Rol {
    // TODO
}

class RolEstudiante extends Rol {
    // TODO
}

class RolProfesor extends Rol {
    // TODO
}

class RolFuncionario extends Rol {
    // TODO
}

class PersonaUCN {
    // TODO
}
