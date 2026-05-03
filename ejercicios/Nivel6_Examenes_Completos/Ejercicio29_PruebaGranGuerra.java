package Nivel6_Examenes_Completos;

/**
 * ============================================
 * EJERCICIO 29: PRUEBA REAL — LA GRAN GUERRA
 * ============================================
 *
 * FUENTE: Prueba R - POO.pdf (P2)
 *
 * ENUNCIADO:
 *   Mapa NxN de Terrenos (max 7x7). Cada Terreno tiene:
 *     nombre, x, y, tipoCultivo (Carne/Maíz), bodegaCarne, bodegaMaíz, casas[]
 *   Casa: nombre, tipo (Precaria/Normal), familia (Personas[])
 *   Persona: nombre, apellido, etnia, oro
 *
 * ARCHIVOS:
 *   data/Terrenos.txt: bloques (cabecera Terreno + N líneas Casa)
 *   data/Familias.txt: cada línea Terreno+Casa+Persona
 *
 * REGLAS SAQUEO al moverse a un terreno:
 *   - Si casa Normal: ejército toma 70% oro, deja 30%
 *   - Si casa Precaria: ejército toma 50% oro, deja 50%
 *   - Si terreno tiene casa Normal Y alguna casa con > 3 miembros:
 *     ejército toma mitad de bodegas (carne, maíz)
 *   - Cada movimiento reduce 2% recursos acumulados (gasto ejército)
 *
 * MOVIMIENTO:
 *   - Inicio (0,0). Norte/Sur/Este/Oeste valida bordes
 *   - Puede volver a terreno previo (re-saquear con lo que quede)
 *
 * META:
 *   Si acumulado >= 1000 oro + 1000 carne + 1000 maíz → "listos para guerra"
 *
 * MENU:
 *   1. Mostrar mapa
 *   2. Mover (N/S/E/O)
 *   3. Mostrar recursos acumulados
 *   0. Salir
 *
 * RESTRICCIONES:
 *   OO completo, sin nested loops, usar referencias.
 *
 * CLASES SUGERIDAS:
 *   Persona, Familia (opcional, podría ser Persona[] dentro de Casa)
 *   Casa abstract → CasaNormal, CasaPrecaria
 *   Terreno (con bodega + casas)
 *   Mapa (Terreno[][] o Terreno[N*N])
 *   Ejercito (recursos acumulados)
 *   Juego (fachada con menú)
 *
 * Usa los Ejercicios 14, 15, 16, 22 como base.
 */

public class Ejercicio29_PruebaGranGuerra {

    public static void main(String[] args) {
        // TODO
    }
}

// TODO
