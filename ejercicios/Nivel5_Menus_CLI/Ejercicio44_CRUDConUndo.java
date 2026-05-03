package Nivel5_Menus_CLI;

import java.util.Scanner;

/**
 * ============================================
 * EJERCICIO 44: CRUD CON UNDO DE LA ULTIMA OPERACION
 * ============================================
 *
 * OBJETIVO: Implementar un patrón Command rudimentario. Guardar última operación
 *           y poder revertirla. Una sola operación de undo (no pila).
 *
 * INSTRUCCIONES:
 * 1. Contacto: id (int), nombre (String), telefono (String). + getters + setters + toString.
 *
 * 2. Agenda:
 *    - contactos: Contacto[20], cantidad
 *    - agregar(Contacto c): hasta 20
 *    - eliminarPorId(int id): retorna Contacto eliminado o null (mueve a la izquierda)
 *    - editarTelefono(int id, String nuevoTel): retorna telefono ANTERIOR o null
 *    - buscar(int id): Contacto o null
 *    - mostrar()
 *
 * 3. Para Undo, mantener:
 *    - String ultimaOp ("AGREGAR", "ELIMINAR", "EDITAR", "NINGUNA")
 *    - Contacto contactoEliminado (para reinsertar)
 *    - int idAgregado (para borrar al revertir agregar)
 *    - int idEditado, String telAnterior
 *
 * 4. MENU:
 *    1. Agregar
 *    2. Eliminar
 *    3. Editar telefono
 *    4. Listar
 *    5. Deshacer ultima operacion
 *    6. Salir
 *
 * 5. Reglas Undo:
 *    - Si ultimaOp == "AGREGAR" → eliminarPorId(idAgregado), poner ultimaOp NINGUNA
 *    - Si ultimaOp == "ELIMINAR" → agregar(contactoEliminado), poner ultimaOp NINGUNA
 *    - Si ultimaOp == "EDITAR" → editarTelefono(idEditado, telAnterior), NINGUNA
 *    - Si NINGUNA → "Nada que deshacer"
 *
 * 6. En el main:
 *    - Semilla con 2 contactos: id 1 "Ana" "111", id 2 "Luis" "222"
 *    - Ejecutar menú
 *
 * Comportamiento esperado:
 *   Agregar (id 3 "Pedro" "333") → ok
 *   Listar → 3 contactos
 *   Deshacer → contacto 3 desaparece. Listar → 2.
 *   Eliminar id 1 → ok
 *   Listar → 1 contacto (Luis)
 *   Deshacer → Ana vuelve. Listar → 2.
 *   Editar tel id 2 a "999" → ok
 *   Deshacer → tel id 2 vuelve a "222"
 *   Salir
 */

public class Ejercicio44_CRUDConUndo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // TODO
    }

    // TODO: helpers de input
}

class Contacto {
    // TODO
}

class Agenda {
    // TODO
}
