# Mock Prueba 2 (H) — Estacionamiento (Factory + Visitor)

> 90 min, en frío. Variante de 2 patrones (Factory + Visitor), rápida.

## Enunciado

- `abstract Ticket` con `patente`, `horas` (private), `tarifaHora()` abstracto, `aceptar(VisitorTicket)`, `toString()`.
  Subtipos: `Auto` (1500/h), `Moto` (800/h), `Camion` (3000/h).
- **Factory**: `TicketFactory.crear(tipo, patente, horas)`.
- **Visitor**: `RecaudacionVisitor` → total recaudado (`tarifaHora * horas`) + conteo por tipo.
- **Capa**: `ISistemaParking` + `SistemaParkingImpl`.
- Lectura: `data/tickets.txt`, formato `tipo;patente;horas`.

## Datos `data/tickets.txt`

```
auto;AA11;3
moto;BB22;5
camion;CC33;2
auto;DD44;1
```

## Salida esperada

```
=== Tickets ===
Auto AA11 (3 h)
Moto BB22 (5 h)
Camion CC33 (2 h)
Auto DD44 (1 h)
Conteo -> Autos: 2, Motos: 1, Camiones: 1
Recaudacion total: $16000.0
```

(1500×3 + 800×5 + 3000×2 + 1500×1 = 16.000)

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Ticket` abstracta + 3 subtipos + `aceptar` + `tarifaHora` | 20 |
| `TicketFactory` (switch + default throw) | 20 |
| `RecaudacionVisitor` (total + conteo) sin `instanceof` | 35 |
| `ISistemaParking` + Impl, programar contra interfaz | 15 |
| Lectura + reglas curso | 10 |

> Misma forma que `Nivel9/Ejercicio78` (flota). ≥90 = top 1%.
