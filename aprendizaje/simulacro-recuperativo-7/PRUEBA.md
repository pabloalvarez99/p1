# Examen Recuperativo (SIMULACRO 7 — COMBINADO B) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Combina 3 twists distintos al simulacro 6: **dos jerarquías que se cruzan** + **ranking** + **escribir a archivo**. EN FRÍO. Datos: `autores.txt`, `libros.txt`. Solución: `../../ejercicios/Nivel9_Integracion/eclipse_editorial/`.

## Instrucciones

1. Lea DOS veces. Herencia. **Visitor** para los cálculos. **Factory** de autores. **Sistema** + toda la **I/O en la App**. Sin ciclos anidados. **javadoc**. Diagrama en papel (20%). Export .zip.

---

## Problema. Editorial (1000 puntos)

Una editorial gestiona **autores** y sus **libros**. Tipos de autor: **Novelista**, **Tecnico**, **Poeta**.

Autores: `codigo`, `rut`, `nombre`. Extra: Novelista → sagas (int); Tecnico → área (texto); Poeta → premios (int).
Libros: `isbn`, `titulo`, `ventas` (int), `codigoAutor` (a qué autor pertenece).

La **regalía** de un autor = (suma de ventas de TODOS sus libros) × `1000` × factor del tipo:
- Novelista ×1.0 · Tecnico ×1.2 · Poeta ×0.8

Archivos (CSV coma): `autores.txt` (`codigo,rut,nombre,tipo,extra`) y `libros.txt` (`isbn,titulo,ventas,codigoAutor`).

## Requerimientos

1. Vía **Visitor**: la **regalía total** y la **regalía total de novelistas**.
2. **Ranking** de autores por regalía **descendente** (selección directa).
3. Liste cada autor: `TIPO: codigo nombre libros=N regalia=...`.
4. **Escriba TODO el reporte (1, 2, 3) a `reporte.txt`** (`BufferedWriter`), además de imprimirlo.

## Consideraciones

- **Un autor por rut**: si el `rut` ya existe, omitir el nuevo (y sus libros quedan sin autor → se ignoran).
- Un libro cuyo `codigoAutor` no existe se ignora.
- `List`. CSV coma. I/O solo en App. Composición: cada autor guarda su lista de libros.

## Ejemplo de ejecución (con los `.txt` de esta carpeta)

```
=== Editorial ===
TotalRegalias: 264000.0
TotalNovelistas: 180000.0
RankingPorRegalia:
1. A1 180000.0
2. A2 60000.0
3. A3 24000.0
ListaAutores:
NOVELISTA: A1 ANA libros=2 regalia=180000.0
TECNICO: A2 BETO libros=1 regalia=60000.0
POETA: A3 CATA libros=1 regalia=24000.0
Reporte escrito en reporte.txt
```
AX (rut 111) se omite; su libro L5 (codigoAutor AX) se ignora. A1 reúne L1(100)+L4(80)=180 ventas → 180×1000×1.0 = 180000.

## Lo nuevo (3 twists combinados, distintos al simulacro 6)

1. **Dos jerarquías**: Autor (con Visitor) + Libro (simple), cruzadas por `codigoAutor`.
2. **Ranking** por selección directa.
3. **Escribir a archivo** (`BufferedWriter`).

## Entregables

- [ ] Diagrama de clases (20%) — Autor + 3 tipos + Visitor + Libro + relación Autor◆──Libro + Factory.
- [ ] Código (80%).
- [ ] .zip a Campus Virtual.

> Compara con `eclipse_editorial/`. Con los simulacros 6 y 7 cubres ambas grandes combinaciones de twists.
