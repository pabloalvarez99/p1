# Mock Prueba 2 (C) — Aerolínea (Factory + Strategy + Visitor)

> 90 min, en frío. Autocorrige con la rúbrica + "salida esperada". Anota fallos en `error-log.md`.

## Enunciado

- `abstract Vuelo` con `codigo`, `pasajeros` (private), `aceptar(VisitorVuelo)`, `toString()`.
  Subtipos: `Nacional`, `Internacional`, `Carga`. Precio base por tipo: nacional 50000, internacional 200000, carga 80000 (método `precioBase()`).
- **Factory**: `VueloFactory.crear(tipo, codigo, pasajeros, temporada)`.
- **Strategy**: `EstrategiaTarifa.precio(base)` por temporada — `Alta` (base × 1.3), `Baja` (base). `SelectorTarifa.seleccionar(temporada)`.
- **Visitor**: `VisitorVuelo` → `OcupacionVisitor` (total pasajeros + conteo por tipo).
- **Capa**: `ISistemaAerolinea` + `SistemaAerolineaImpl`.
- Lectura: `data/vuelos.txt`, formato `tipo;codigo;pasajeros;temporada`.

## Datos `data/vuelos.txt`

```
nacional;LA100;150;alta
internacional;LA800;300;baja
carga;LA900;0;alta
nacional;LA200;120;baja
```

## Salida esperada

```
=== Vuelos ===
Nacional LA100 (150 pax)
Internacional LA800 (300 pax)
Carga LA900 (0 pax)
Nacional LA200 (120 pax)
Conteo -> Nacionales: 2, Internacionales: 1, Carga: 1
Total pasajeros: 570
Precio LA100: $65000.0
Precio LA800: $200000.0
Precio LA900: $104000.0
Precio LA200: $50000.0
```

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Vuelo` abstracta + 3 subtipos + `aceptar` + `precioBase()` | 15 |
| `VueloFactory` (switch + default throw) | 15 |
| `EstrategiaTarifa` (alta/baja) + `SelectorTarifa` | 20 |
| `OcupacionVisitor` (total + conteo) sin `instanceof` | 25 |
| `ISistemaAerolinea` + Impl, programar contra interfaz | 15 |
| Lectura archivo + reglas curso | 10 |

> Mapea a `Nivel9/Ejercicio74` (tienda) cambiando dominio. ≥90 = top 1%.
