# Examen Recuperativo (SIMULACRO 6 — COMBINADO) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Simulacro final, el más completo: **combina 4 twists en un problema** — Factory de Sistemas (2 variantes) + **menú CLI** + **ranking** + **Visitor que muta**. Si pasas este, pasas el recuperativo. EN FRÍO. Datos: `jugadores.txt`, `partidas.txt`. Solución: `../../ejercicios/Nivel9_Integracion/eclipse_torneo/`.

## Instrucciones

1. Lea DOS veces. Herencia. **Visitor** para los cálculos. **Factory** de tipos + **Factory de Sistemas**. **Sistema** + toda la **I/O en la App**. Sin ciclos anidados. **javadoc**. Diagrama en papel (20%). Export .zip.

---

## Problema. Torneo de eSports (1000 puntos)

Un torneo gestiona **jugadores** de 3 disciplinas: **Fps**, **Moba**, **Estrategia**.

Todos tienen: `codigo`, `rut`, `nombre`. Extra por tipo:

| Tipo | Extra |
|---|---|
| Fps | precisión (entero) |
| Moba | rango (entero) |
| Estrategia | APM, acciones por minuto (entero) |

**Premio** por jugador (sobre partidas jugadas):
- **Fps:** `500 · partidas`; si `precisión ≥ 1400`, **+1000** de bonus.
- **Moba:** `400 · partidas`.
- **Estrategia:** `600 · partidas`.

El Visitor debe **guardar** el premio calculado en cada jugador (se usa luego para el ranking).

Archivos (CSV coma): `jugadores.txt` (`codigo,rut,nombre,tipo,extra`) y `partidas.txt` (`codigo,n`; si el código se repite, **acumular**).

## Requerimientos

La app ofrece un **menú** (se repite hasta salir):
```
--- TORNEO ESPORTS ---
1. Reporte torneo NORMAL
2. Reporte torneo CLASIFICATORIO
0. Salir
```

Cada reporte (opción 1 o 2) crea el Sistema correspondiente vía `SistemaFactory.getSistema(tipo)` y muestra:
- **Total** de premios y **total de premios FPS** (vía **Visitor**).
- **Ranking** de jugadores por premio **descendente** (selección directa, sin sort).

Variantes de Sistema:
- **0 = Normal:** cuenta todas las partidas.
- **1 = Clasificatorio:** solo cuentan los jugadores con **≥ 3 partidas** (si no, 0 partidas → sin premio).

## Consideraciones

- **Un jugador por rut**: si el `rut` ya existe, **omitir** el nuevo.
- `List`. CSV coma. I/O solo en App. Menú con `while`+`switch`, guarda `hasNextLine()`.

## Ejemplo de ejecución (entrada: `1`, `2`, `0`)

```
--- TORNEO ESPORTS ---
1. Reporte torneo NORMAL
2. Reporte torneo CLASIFICATORIO
0. Salir
== NORMAL ==
TotalPremios: 10900.0
TotalFps: 7500.0
Ranking:
1. J3 5000.0
2. J2 2800.0
3. J1 2500.0
4. J4 600.0
--- TORNEO ESPORTS ---
1. Reporte torneo NORMAL
2. Reporte torneo CLASIFICATORIO
0. Salir
== CLASIFICATORIO ==
TotalPremios: 10300.0
TotalFps: 7500.0
Ranking:
1. J3 5000.0
2. J2 2800.0
3. J1 2500.0
4. J4 0.0
--- TORNEO ESPORTS ---
1. Reporte torneo NORMAL
2. Reporte torneo CLASIFICATORIO
0. Salir
Saliendo
```
JX (rut 111) se omite. J2 acumula 5+2=7. J1 fps precisión 1500≥1400 → +1000 bonus (premio 2500). J4 estrategia 1 partida: en CLASIFICATORIO baja a 0 → premio 0.

## Lo nuevo (4 twists combinados)

1. **Factory de Sistemas** (Normal/Clasificatorio).
2. **Menú CLI** sobre el sistema.
3. **Visitor que muta** (guarda el premio en el jugador).
4. **Ranking** por selección directa.

## Entregables

- [ ] Diagrama de clases (20%) — jerarquía Jugador + Visitor + SistemaBase/2 variantes + Factories.
- [ ] Código (80%).
- [ ] .zip a Campus Virtual.

> Compara con `eclipse_torneo/`. Este es el simulacro más difícil del set: si lo dominas, el examen real se siente cómodo.
