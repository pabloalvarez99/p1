package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 08: ELIMINAR DE ARREGLO + CONTAR POR CONDICION
 * ============================================
 *
 * OBJETIVO: Eliminar elemento manteniendo orden, contar con criterio.
 *
 * INSTRUCCIONES:
 * 1. Clase Tarea:
 *    - id (int), titulo (String), prioridad (int 1-5), completada (boolean)
 *    - constructor (id, titulo, prioridad). completada = false.
 *    - getters, setCompletada(boolean), toString()
 *
 * 2. Clase ListaTareas:
 *    - tareas: Tarea[20]
 *    - cantidad: int
 *    - agregar(Tarea t): hasta 20
 *    - eliminarPorId(int id):
 *      * Encuentra índice, retorna false si no existe
 *      * Mueve elementos siguientes una posición a la izquierda
 *      * Decrementa cantidad
 *      * 1 loop encuentra, 1 loop mueve. NO anidados.
 *    - contarPendientes(): cuántas tareas NO completadas (1 loop)
 *    - contarPorPrioridadMinima(int prio): tareas con prioridad >= prio
 *    - mostrar()
 *
 * 3. En el main:
 *    - Agregar 5 tareas (ids 1..5, prioridades 1,3,5,2,4)
 *    - Marcar tarea 2 y 4 completadas
 *    - Contar pendientes (3)
 *    - Contar prioridad >= 3 (3: ids 2,3,5)
 *    - Eliminar tarea id 3
 *    - Mostrar resultantes (4 tareas)
 *
 * SALIDA ESPERADA:
 * Pendientes: 3
 * Prio >= 3: 3
 * Eliminar id 3: true
 * Tareas restantes:
 * 1 - Tarea1 (prio 1) [pendiente]
 * 2 - Tarea2 (prio 3) [completada]
 * 4 - Tarea4 (prio 2) [completada]
 * 5 - Tarea5 (prio 4) [pendiente]
 */

public class Ejercicio08_EliminarYContar {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO: clase Tarea
class Tarea {
    // TODO
}

// TODO: clase ListaTareas
class ListaTareas {
    // TODO: arreglo + cantidad

    // TODO: agregar

    // TODO: eliminarPorId

    // TODO: contarPendientes

    // TODO: contarPorPrioridadMinima

    // TODO: mostrar
}
