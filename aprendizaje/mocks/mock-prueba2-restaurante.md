# Mock Prueba 2 (D) — Restaurante (Factory + Strategy + Visitor)

> 90 min, en frío. Autocorrige con rúbrica + salida esperada.

## Enunciado

- `abstract Plato` con `nombre`, `precio` (private), `aceptar(VisitorPlato)`, `toString()`.
  Subtipos: `Entrada`, `Fondo`, `Postre`.
- **Factory**: `PlatoFactory.crear(tipo, nombre, precio)`.
- **Visitor**: `CuentaVisitor` → subtotal (suma precios) + conteo por categoría.
- **Strategy**: `EstrategiaPropina.calcular(subtotal)` por servicio — `Local` (10%), `Delivery` (0%), `Evento` (20%). `SelectorPropina.seleccionar(servicio)`.
- **Capa**: `ISistemaRestaurante` + `SistemaRestauranteImpl`.
- Lectura: `data/pedido.txt`, formato `tipo;nombre;precio`. El servicio es un parámetro del `main` (usa `"evento"` para la salida esperada).

## Datos `data/pedido.txt`

```
entrada;Empanada;3000
fondo;Lomo;12000
postre;Helado;4000
fondo;Pasta;9000
```

## Salida esperada (servicio = evento)

```
=== Pedido ===
Entrada Empanada $3000.0
Fondo Lomo $12000.0
Postre Helado $4000.0
Fondo Pasta $9000.0
Conteo -> Entradas: 1, Fondos: 2, Postres: 1
Subtotal: $28000.0
Propina (evento): $5600.0
Total: $33600.0
```

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Plato` abstracta + 3 subtipos + `aceptar` | 15 |
| `PlatoFactory` (switch + default throw) | 15 |
| `EstrategiaPropina` (3 servicios) + `SelectorPropina` | 20 |
| `CuentaVisitor` (subtotal + conteo) sin `instanceof` | 25 |
| `ISistemaRestaurante` + Impl | 15 |
| Lectura archivo + reglas curso | 10 |

> Total = subtotal + propina. ≥90 = top 1%.
