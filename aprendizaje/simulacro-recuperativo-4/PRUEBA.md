# Examen Recuperativo (SIMULACRO 4) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Simulacro 4, twist nuevo: **menú interactivo** (`while`+`switch`) sobre el sistema. Siéntalo EN FRÍO. Datos: `libros.txt`. Solución (NO mirar hasta terminar): `../../ejercicios/Nivel9_Integracion/eclipse_biblioteca2/`.

## Instrucciones

1. Lea DOS veces. Herencia. **Visitor** para las consultas. **Factory** para los tipos. **Sistema** + toda la **I/O en la App**. Sin ciclos anidados. **javadoc** en operaciones del Sistema. Diagrama en papel (20%). Export .zip.

---

## Problema. Catálogo de Biblioteca (1000 puntos)

Una biblioteca gestiona **libros** de 3 formatos: **Fisico**, **Digital**, **Audiolibro**.

Todos tienen: `codigo`, `titulo`, `copias` (entero). No hay característica extra adicional (el formato es el tipo).

Archivo `libros.txt`:
```
codigo,tipo,titulo,copias
```

## Requerimientos

La aplicación carga el archivo y ofrece un **menú** que se repite hasta elegir salir:

```
--- BIBLIOTECA ---
1. Catalogo
2. Conteo + copias
0. Salir
```

- Opción **1** (vía **Visitor**): imprime el catálogo, una línea por libro con una marca por formato: `[F]`/`[D]`/`[A]` + título.
- Opción **2** (vía **Visitor**): imprime el conteo por formato y el total de copias.
- Opción **0**: imprime `Saliendo` y termina.
- Cualquier otra: `Opcion invalida`.

## Consideraciones

- El menú se **reimprime** en cada vuelta. Use `while (sc.hasNextLine())` para no romper si se acaba la entrada.
- `List`. CSV coma. I/O solo en App. Las dos consultas usan Visitor distinto.

## Ejemplo de ejecución (entrada: `1`, `2`, `0`)

```
--- BIBLIOTECA ---
1. Catalogo
2. Conteo + copias
0. Salir
=== Catalogo ===
[F] El Quijote
[D] Cien Anos
[F] Rayuela
[A] La Odisea
--- BIBLIOTECA ---
1. Catalogo
2. Conteo + copias
0. Salir
Conteo -> Fisicos: 2, Digitales: 1, Audiolibros: 1
Total copias: 18
--- BIBLIOTECA ---
1. Catalogo
2. Conteo + copias
0. Salir
Saliendo
```

## Lo nuevo (twist)

- **Menú CLI** con `while`+`switch` leyendo de `System.in`. Guarda `hasNextLine()`.
- Dos consultas, **dos Visitors** sobre la misma jerarquía.

## Entregables

- [ ] Diagrama de clases en papel (20%).
- [ ] Código (80%): herencia + 2 Visitors + Factory + Sistema + App con menú.
- [ ] .zip a Campus Virtual.

> Compara con `eclipse_biblioteca2/`. En Eclipse, escribe las opciones en la consola (no por pipe).
