# Mocks — exámenes simulados

Siéntalos **en frío, 90 min, libro cerrado**. Autocorrige con la rúbrica + "salida esperada" de cada archivo. Cada fallo → `../error-log.md`.

| Mock | Prueba | Patrones / twist | Dificultad |
|---|---|---|---|
| `mock-prueba1.md` | P1 | herencia · composición · archivo · menú | media |
| `mock-prueba2-parking.md` | P2 | Factory + Visitor | baja |
| `mock-prueba2.md` | P2 | Factory + Strategy + Visitor (biblioteca) | media |
| `mock-prueba2-restaurante.md` | P2 | Factory + Strategy + Visitor | media |
| `mock-prueba2-aerolinea.md` | P2 | Factory + Strategy + Visitor | media |
| `mock-prueba2-gimnasio.md` | P2 | Factory + Strategy + Visitor | media |
| `mock-prueba2-rpg.md` | P2 | Factory + Strategy + Visitor (escuadrón) | media-alta |
| `mock-prueba2-banco-b.md` | P2 | Visitor + twist "tipo no participa" | alta |
| `mock-prueba2-hotel.md` | P2 | Factory + Visitor + twist overlap | alta |

## Orden recomendado para el finde

1. `parking` (calienta, 2 patrones).
2. `mock-prueba2` biblioteca (3 patrones, el estándar).
3. `rpg` o `restaurante` (repite el patrón en otro dominio).
4. `banco-b` (twist: tipo que no participa).
5. `hotel` (twist: validación de solape — el más difícil).

> Meta: ≥90% en cada uno bajo tiempo. Si fallas, identifica el twist, vuelve al ejercicio resuelto de `../../ejercicios/Nivel9_Integracion/` correspondiente, y repite el mock 1 día después.
