package Nivel5_Menus_CLI;

import java.util.Scanner;

/**
 * ============================================
 * EJERCICIO 45: PARSER DE COMANDOS LINEA-A-LINEA (estilo REPL)
 * ============================================
 *
 * OBJETIVO: En lugar de menú numerado, leer comando + argumentos en una línea.
 *           Despachar a operación. Práctica de split y validación de argumentos.
 *
 * GRAMATICA:
 *   add <id> <nombre> <prioridad>     → agrega tarea (prioridad 1-5)
 *   done <id>                         → marca tarea como completada
 *   rm <id>                           → elimina tarea
 *   list                              → lista todas
 *   list pendientes                   → lista solo pendientes
 *   list prio>=N                      → lista con prioridad >= N
 *   stats                             → cantidad total / pendientes / completadas
 *   help                              → muestra comandos
 *   exit                              → termina
 *
 *   nombre puede tener espacios → todos los tokens entre prio y final cuentan
 *   ⇒ regla: split por " " con límite. Para `add` consume primer token id, último prioridad,
 *     y todo lo del medio se UNE como nombre con String.join(" ", arr...).
 *
 * INSTRUCCIONES:
 * 1. TareaP: id (int), nombre (String), prioridad (int), completada (bool). + toString.
 * 2. ListaP:
 *    - tareas: TareaP[50], cantidad
 *    - agregar / eliminarPorId / marcarCompletada
 *    - listarTodas() / listarPendientes() / listarPrioMin(int p)
 *    - cantidadTotal / cantidadPendientes / cantidadCompletadas
 *
 * 3. Main: while loop leyendo sc.nextLine().trim().
 *    - Si línea vacía → continue
 *    - Split por espacios. Token[0] = comando.
 *    - switch sobre comando.
 *    - Para `list pendientes` y `list prio>=N` → revisa tokens[1].
 *    - Errores: "Comando desconocido", "Argumentos invalidos", "Tarea no existe".
 *
 * 4. Validar todos los inputs. Nunca crashear con NumberFormatException; capturar.
 *
 * 5. En el main:
 *    - Imprimir prompt "> "
 *    - Procesar hasta `exit`
 *
 * Sesión de ejemplo (no obligatorio match exacto):
 *    > add 1 Comprar pan 3
 *    OK id=1
 *    > add 2 Llamar abuela 5
 *    OK id=2
 *    > add 3 Estudiar POO 4
 *    OK id=3
 *    > done 2
 *    OK id=2 completada
 *    > list pendientes
 *    1 - Comprar pan (prio 3) [pendiente]
 *    3 - Estudiar POO (prio 4) [pendiente]
 *    > list prio>=4
 *    2 - Llamar abuela (prio 5) [completada]
 *    3 - Estudiar POO (prio 4) [pendiente]
 *    > stats
 *    Total 3 Pendientes 2 Completadas 1
 *    > exit
 */

public class Ejercicio45_ParserComandos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // TODO
    }

    // TODO: métodos helper para parsear tokens y unir nombre
}

class TareaP {
    // TODO
}

class ListaP {
    // TODO
}
