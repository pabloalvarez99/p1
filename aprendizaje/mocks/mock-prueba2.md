# Mock Prueba 2 — Biblioteca Digital (Factory + Strategy + Visitor)

> Tiempo: **90 min**, libro cerrado. Combina patrones + capas + lectura de archivo, como la Segunda Prueba real.
> Temas P2: interfaces, `ISistema`/`Impl`, Factory, Strategy, Visitor, double dispatch. Referencia de idioma: `Nivel9_Integracion`.

## Enunciado

Sistema de biblioteca con recursos heterogéneos y multas por socio.

- `abstract Recurso` con `titulo` (private), `aceptar(VisitorRecurso)`, `toString()`.
  Subtipos: `Libro`, `Revista`, `Audiolibro`.
- **Factory**: `RecursoFactory.crear(tipo, titulo)` con `switch` expression + `default -> throw`.
- **Strategy**: `EstrategiaMulta.calcular(diasAtraso)` con variantes por socio:
  `Estudiante` (100/día), `Docente` (50/día), `Externo` (200/día).
  `SelectorMulta.seleccionar(tipoSocio)` devuelve la estrategia.
- **Visitor**: `VisitorRecurso` con `visitar(Libro)`, `visitar(Revista)`, `visitar(Audiolibro)`.
  `ConteoVisitor` cuenta por tipo. `CatalogoVisitor` arma un listado de texto.
- **Capa**: `ISistemaBiblioteca` (agregarRecurso, conteo, catalogo) + `SistemaBibliotecaImpl`.
- Lectura: `data/recursos.txt`, formato `tipo;titulo`.

## Formato `data/recursos.txt`

```
libro;Cien Anos de Soledad
revista;National Geographic
audiolibro;El Principito
libro;Rayuela
```

## Reglas (pauta)

- Programar contra la interfaz (`ISistemaBiblioteca s = new SistemaBibliotecaImpl()`).
- Visitor con double dispatch: cada `Recurso.aceptar(v)` hace `v.visitar(this)`. **Sin `instanceof`.**
- Factory retorna la abstracción, no la concreta.
- Strategy: la decisión vive en el `Selector`, no en el cliente.
- Atributos `private`, sin loops anidados. (En la Prueba 2 real `List` está permitido; CSV suele ser **coma**. Ver `examen-real-analisis.md`.)

## Salida esperada

```
=== Catalogo ===
[Libro] Cien Anos de Soledad
[Revista] National Geographic
[Audiolibro] El Principito
[Libro] Rayuela
Conteo -> Libros: 2, Revistas: 1, Audiolibros: 1
Multa estudiante (5 dias): $500
Multa docente (5 dias): $250
Multa externo (5 dias): $1000
```

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Recurso` abstracta + 3 subtipos + `aceptar` (double dispatch) | 15 |
| `RecursoFactory` (switch expr + default throw, retorna abstracción) | 15 |
| `EstrategiaMulta` 3 variantes + `SelectorMulta` | 20 |
| `VisitorRecurso` + `ConteoVisitor` + `CatalogoVisitor` sin `instanceof` | 25 |
| `ISistemaBiblioteca` + Impl, programar contra interfaz | 15 |
| Lectura archivo + reglas curso (private, arreglos fijos, sin loop anidado) | 10 |

**≥90 = top 1%.** Punto de teoría frecuente: "¿por qué Visitor y no `instanceof`? ¿qué cuesta agregar un tipo nuevo?" — tenlo en una frase.

## Pista de arranque (NO mires hasta intentar 20 min)

Estructura igual a `Nivel9_Integracion/Ejercicio62` (Factory+Visitor+ISistema) fusionado con el Strategy+Selector de `Ejercicio63`. Si lo armaste sin mirar = estás en nivel de prueba.
