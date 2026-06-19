# Diagnóstico Día 1 — mapa de huecos (en frío)

> Hazlo SIN apuntes, cronometrado. No es para "aprobar"; es para saber dónde empezar.
> Anota cada fallo en `error-log.md`. Al final, mira "Interpretación".

## Bloque A — Conceptos (recall, 15 min). Responde en voz alta o por escrito.

1. Diferencia entre `abstract class` e `interface`. ¿Cuándo cada una?
2. ¿Qué es polimorfismo? Da un ejemplo con un arreglo heterogéneo.
3. ¿Por qué el padre NO debe usar `instanceof`? ¿Qué se hace en su lugar?
4. ¿Qué hace `static` en un atributo vs en un método?
5. Explica encapsulación: ¿por qué `private` + getters?
6. ¿Qué problema resuelve cada patrón? Singleton / Factory / Strategy / Visitor (1 frase c/u).
7. ¿Qué es double dispatch?
8. ¿Qué significa "programar contra la interfaz"?

## Bloque B — Construir en frío (cronometrado). Compila + corre cada uno.

| # | Tarea | Meta | Banco de referencia (mira DESPUÉS) |
|---|---|---|---|
| B1 | Clase `Persona` (private, ctor, `toString`) + arreglo fijo de 3 | 6 min | `Nivel1` |
| B2 | Jerarquía `abstract Figura` + 2 subtipos + área polimórfica | 8 min | `Nivel1`/`Nivel2` |
| B3 | `ISistema` + `SistemaImpl` con `agregar` (sin duplicados) | 8 min | `Nivel7/Ejercicio49` |
| B4 | Factory de 3 tipos desde un String | 8 min | `Nivel8/Ejercicio51` |
| B5 | Strategy con 2 algoritmos + selector | 8 min | `Nivel8/Ejercicio52` |
| B6 | Visitor sobre 3 tipos con 1 operación (double dispatch) | 12 min | `Nivel8/Ejercicio53` |
| B7 | Leer un `.txt` `a;b;c` y construir objetos | 10 min | `Nivel4` / `Nivel9/Ejercicio62` |

## Interpretación → dónde empiezas el blueprint

- **Fallaste A1–A5 o B1–B2** → empieza en **Fase 0/1** (fundamentos). No saltes.
- **A1–A5 y B1–B2 ok, pero B3 flojo** → empieza en **Fase 2** (interfaces/arquitectura).
- **B3 ok, B4–B6 fallan** → vas directo a **Fase 3** (patrones). Es tu zona de crecimiento.
- **B4–B6 ok pero B7/combinaciones flojas** → **Fase 4** (integración) + simulacros.

> Reglas del curso que evalúan SIEMPRE (chequea tu código): `private`, arreglos fijos, sin loops anidados (extraer método), `toString()`, validar al insertar, sin `instanceof` en el padre.

## Re-test

Repite este diagnóstico el Día 30 y el Día 75. Sube el % y baja el tiempo = progreso medible hacia top 1%.
