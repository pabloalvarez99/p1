# Mock Prueba 2 (B) — RPG: Escuadrón (Factory + Strategy + Visitor)

> Tiempo: **90 min**, en frío. 2º simulacro P2 en dominio distinto (estilo ayudantía RPG del curso). Autocorrige con rúbrica → `error-log.md`.

## Enunciado

Sistema de combate por escuadrón con clases de personaje heterogéneas.

- `abstract Personaje` con `nombre`, `vida` (private), `aceptar(VisitorPersonaje)`, `toString()`.
  Subtipos: `Guerrero`, `Mago`, `Arquero`.
- **Factory**: `PersonajeFactory.crear(clase, nombre, vida)` (switch expr + `default -> throw`).
- **Strategy**: `EstrategiaAtaque.danio(nivel)` por estilo:
  `Cuerpo` (nivel*10), `Magico` (nivel*8 + 20), `Distancia` (nivel*7).
  `SelectorAtaque.seleccionar(clase)` → estilo según clase (guerrero→cuerpo, mago→magico, arquero→distancia).
- **Visitor**: `VisitorPersonaje` con `visitar(Guerrero/Mago/Arquero)`.
  `CensoVisitor` (conteo por clase + vida total). `ReporteVisitor` (listado).
- **Capa**: `ISistemaJuego` (reclutar, censo, reporte) + `SistemaJuegoImpl`.
- Lectura: `data/escuadron.txt`, formato `clase;nombre;vida`.

## Formato `data/escuadron.txt`

```
guerrero;Aldric;120
mago;Lyra;70
arquero;Finn;90
guerrero;Bjorn;130
```

## Reglas (pauta)

- Programar contra `ISistemaJuego`. Visitor con double dispatch, **sin `instanceof`**.
- Factory retorna `Personaje` (abstracción). Strategy: decisión en el `Selector`.
- `private`, sin loops anidados, `toString()`. (P2 real: `List` OK, CSV coma — ver `examen-real-analisis.md`.)

## Salida esperada (nivel de ataque = 5)

```
=== Escuadron ===
Guerrero Aldric (120 HP)
Mago Lyra (70 HP)
Arquero Finn (90 HP)
Guerrero Bjorn (130 HP)
Censo -> Guerreros: 2, Magos: 1, Arqueros: 1
Vida total: 410
Danio Aldric (cuerpo): 50
Danio Lyra (magico): 60
Danio Finn (distancia): 35
Danio Bjorn (cuerpo): 50
```

(Cuerpo 5*10=50; Mágico 5*8+20=60; Distancia 5*7=35; vida 120+70+90+130=410)

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Personaje` abstracta + 3 subtipos + `aceptar` (double dispatch) | 15 |
| `PersonajeFactory` (switch expr + default throw, retorna abstracción) | 15 |
| `EstrategiaAtaque` 3 estilos + `SelectorAtaque` por clase | 20 |
| `VisitorPersonaje` + `CensoVisitor` + `ReporteVisitor` sin `instanceof` | 25 |
| `ISistemaJuego` + Impl, programar contra interfaz | 15 |
| Lectura archivo + reglas curso | 10 |

**≥90 = top 1%.** Plantilla mental: idéntico a `Nivel9/Ejercicio68` (Zoo) cambiando dominio. Si lo armas sin mirar el Zoo → estás listo.
