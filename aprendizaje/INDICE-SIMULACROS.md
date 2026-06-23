# Índice de simulacros — Examen Recuperativo

11 sistemas estilo prueba real, **todos compilan/corren y con salida verificada a mano**. Cada simulacro: enunciado formato real (`PRUEBA.md`) + `.txt` handout en `aprendizaje/simulacro-*/`; solución en `ejercicios/Nivel9_Integracion/eclipse_*/`.

| # | Simulacro (enunciado) | Solución | Dominio | Twist / wrinkle | Salida clave |
|---|---|---|---|---|---|
| real | — (examen 2024) | `eclipse_estacionamiento` | Estacionamiento UCN | SistemaFactory 2 variantes + join | NORMAL 486/42/3588 |
| 1 | `mocks/mock-recuperativo-bodegas.md` | `eclipse_bodegas` | Bodegas | filtros + sistema estricto | 2900 / 2500 |
| 2 | `mocks/mock-recuperativo-festival.md` | `eclipse_festival` | Festival bandas | ranking + visitor que muta | 5950 / 5200 |
| 3 | `simulacro-recuperativo/` | `eclipse_reciclaje` | Reciclaje | tipo sin usar kilos | 6600 / 5000 |
| 4 | `simulacro-recuperativo-2/` | `eclipse_universidad2` | Matrícula | 2 jerarquías + join 3 archivos | 20200 / 14000 |
| 5 | `simulacro-recuperativo-3/` | `eclipse_veterinaria` | Veterinaria | escribir a archivo (BufferedWriter) | 83000 |
| 6 | `simulacro-recuperativo-4/` | `eclipse_biblioteca2` | Biblioteca | menú CLI (while+switch) | copias 18 |
| 7 | `simulacro-recuperativo-5/` | `eclipse_telecom` | Telecom | 3 variantes de Sistema + sobrepaso | 29750/14750/13800 |
| 8 | `simulacro-recuperativo-6/` | `eclipse_torneo` | Torneo eSports | 4 twists combinados (Factory+menú+ranking+muta) | 10900 / 10300 |
| 9 | `simulacro-recuperativo-7/` | `eclipse_editorial` | Editorial | 2 jerarquías + ranking + archivo | 264000 |
| 10 | `simulacro-recuperativo-8/` | `eclipse_granja` | Granja | promedio en Visitor | 25000/18.0 |
| 11 | `simulacro-recuperativo-9/` | `eclipse_farmacia` | Farmacia | reporte agrupado por tipo (subtotales) | 40000 / 31000 |

## Cómo usar (lo que SÍ sube la nota)

1. Elige un simulacro. Abre solo su `PRUEBA.md` (NO la solución).
2. En Eclipse, proyecto nuevo, packages `logica`/`dominio`, pon los `.txt` en la raíz.
3. Resuélvelo **en frío, cronometrado** (apunta a < 2 h).
4. Corre, compara con el "ejemplo de ejecución" del enunciado.
5. Recién ahí abre `eclipse_*/` y compara tu código con la solución.
6. Anota lo que fallaste → repítelo en otro simulacro.

## Orden recomendado (de menor a mayor dificultad)

Reciclaje → Bodegas → Farmacia → Granja → Veterinaria → Biblioteca → Festival → Telecom → Universidad2 → Editorial → **Estacionamiento (el real)** → Torneo (el más duro).

## Mecánicas cubiertas (todas verificadas)

Visitor (lee / muta / buckets por tipo / promedio) · Factory de tipos · Factory de Sistemas (2 y 3 variantes) · join 2 y 3 archivos + acumular · unicidad por clave · filtros condicionales · fórmula condicional por tipo · ranking por selección directa · escribir a archivo · menú CLI · reporte agrupado · I/O solo en App · `List` · CSV coma · sin ciclos anidados · javadoc.

> Convenciones del examen real en `examen-real-analisis.md`. Diagrama en papel: `diagrama-clases-guia.md`. Plan del día: `dia-de-prueba.md`. Esqueleto memorizable: `esqueleto-recuperativo.md`.
