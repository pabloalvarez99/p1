# Mock Prueba 2 (F) — Hotel (Factory + Visitor + TWIST: validar solape)

> 90 min, en frío. Difícil: practica validación de **overlap de rangos** (twist #4) + composición.

## Enunciado

- `abstract Habitacion` con `numero`, `precioNoche()` abstracto, `aceptar(VisitorHab)`, `toString()`.
  Subtipos: `Simple` (30000), `Doble` (50000), `Suite` (100000).
- **Factory**: `HabitacionFactory.crear(tipo, numero)`.
- `Reserva` (composición): tiene una `Habitacion` + `diaInicio` + `diaFin`. Noches = `diaFin - diaInicio`.
- **Sistema** `ISistemaHotel`: `agregar(Reserva)` **rechaza** si se solapa con otra reserva del MISMO número de habitación. Dos rangos `[a,b]` y `[c,d]` se solapan si `a < d && c < b`. Al rechazar imprime el aviso.
- **Visitor**: `VisitorHab` → conteo por tipo + ingreso total (`precioNoche * noches`).
- Lectura: `data/reservas.txt`, formato `tipoHab;numero;diaInicio;diaFin`.

## Datos `data/reservas.txt`

```
simple;101;1;5
doble;102;3;7
simple;101;4;6
suite;201;1;10
```

## Salida esperada

```
Reserva rechazada (solapa): 101 [4-6]
=== Reservas ===
Simple 101 [1-5]
Doble 102 [3-7]
Suite 201 [1-10]
Conteo -> Simple: 1, Doble: 1, Suite: 1
Ingreso total: $1220000.0
```

(101[1-5] vs 101[4-6] → 1<6 && 4<5 → solapa → rechaza. Ingresos: 30000×4 + 50000×4 + 100000×9 = 1.220.000)

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Habitacion` abstracta + 3 subtipos + `aceptar` + `precioNoche` | 15 |
| `HabitacionFactory` | 10 |
| `Reserva` (composición) + noches | 10 |
| **Validación de solape** (método `seSolapa` extraído, sin loop anidado) | 30 |
| `VisitorHab` (conteo + ingresos) sin `instanceof` | 25 |
| Lectura + reglas curso | 10 |

> El solape es el corazón del ejercicio. Extrae `seSolapa(numero, ini, fin)` que recorre las reservas existentes. ≥90 = top 1%.
