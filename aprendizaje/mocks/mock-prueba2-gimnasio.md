# Mock Prueba 2 (G) — Gimnasio (Factory + Strategy + Visitor)

> 90 min, en frío. Autocorrige con rúbrica + salida esperada.

## Enunciado

- `abstract Membresia` con `socio`, `pago` (forma de pago), `precioBase()` abstracto, `aceptar(VisitorMembresia)`, `toString()`.
  Subtipos: `Mensual` (25000), `Trimestral` (65000), `Anual` (220000).
- **Factory**: `MembresiaFactory.crear(tipo, socio, pago)`.
- **Visitor**: `IngresoVisitor` → ingreso base total + conteo por tipo.
- **Strategy**: `EstrategiaPago.aplicar(base)` por forma de pago — `Efectivo` (×0.9), `Transferencia` (×0.95), `Tarjeta` (×1.0). `SelectorPago.seleccionar(pago)`. Se suma para el ingreso con descuentos.
- **Capa**: `ISistemaGimnasio` + `SistemaGimnasioImpl`.
- Lectura: `data/membresias.txt`, formato `tipo;socio;pago`.

## Datos `data/membresias.txt`

```
mensual;Ana;efectivo
anual;Beto;tarjeta
trimestral;Cata;transferencia
mensual;Dani;tarjeta
```

## Salida esperada

```
=== Membresias ===
Mensual Ana (efectivo)
Anual Beto (tarjeta)
Trimestral Cata (transferencia)
Mensual Dani (tarjeta)
Conteo -> Mensual: 2, Trimestral: 1, Anual: 1
Ingreso base: $335000.0
Ingreso con descuentos: $329250.0
```

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Membresia` abstracta + 3 subtipos + `aceptar` + `precioBase` | 15 |
| `MembresiaFactory` (switch + default throw) | 15 |
| `EstrategiaPago` (3 formas) + `SelectorPago` | 20 |
| `IngresoVisitor` (base + conteo) sin `instanceof` | 25 |
| `ISistemaGimnasio` + Impl | 15 |
| Lectura + reglas curso | 10 |

> Misma forma que `Nivel9/Ejercicio77` (streaming). ≥90 = top 1%.
