# 🎯 Examen Recuperativo — TU PRÓXIMA PRUEBA (prep enfocada)

> Tu próxima prueba es el **Examen Recuperativo / Recalificación** (`Material Pruebas Pasadas/Recas`). El de referencia es del **8-jul-2024: Gestión de Estacionamiento UCN**. Esta es la prep específica. Solución completa y verificada: `../ejercicios/Nivel9_Integracion/eclipse_estacionamiento/`.

## Formato del recuperativo

- **3 horas, 1 solo problema grande (1000 pts), 60% = 4.0.**
- Entregables: **Diagrama de clases (20%)** en papel + **Código Java (80%)**.
- Export **.zip** (Export ▸ Archive File) a Campus Virtual. JRE 17. Hojas sin nombre no se revisan.

## Lo que SÍ o SÍ evalúa (del examen real)

1. **Visitor obligatorio** — para las consultas de cálculo/agregación. ES el patrón.
2. **Factory** — para crear los tipos (vehículos).
3. **Sistema** (arquitectura de clase) + a veces **un Factory que crea variantes del Sistema** (`SistemaFactory.getSistema(tipo)`).
4. **Herencia** + clase abstracta base.
5. **Lectura de archivo(s)** — puede ser **join de 2 archivos** cruzados por una clave (patente), con **acumulación** si la clave se repite.
6. **Reglas de negocio** tipo: unicidad (un dueño = un vehículo → omitir repetido), filtros (autos >6 asientos, camiones <2 ton), fórmulas condicionales por tipo.
7. **I/O solo en App**, `List` permitido, **CSV con coma**, **sin ciclos anidados**, **javadoc** en las operaciones del Sistema.
8. "Pensar en el futuro": fácil agregar un tipo nuevo (= Factory + Visitor bien hechos).

## Las 4 mecánicas NUEVAS que trae (no estaban en P1/P2 normal)

| Mecánica | Cómo se resuelve | Dónde verla |
|---|---|---|
| **Factory de Sistemas** (2 variantes) | `SistemaFactory.getSistema(0/1)` → `SistemaNormal`/`SistemaAlternativo`; comparten `SistemaBase`, difieren en un método (`minutosEfectivos`) = Template Method | `eclipse_estacionamiento/dominio/Sistema*` |
| **Join 2 archivos + acumular** | leer vehículos → `List`; leer tiempos → `buscarPorPatente` + `addMinutos` (acumula) | `App.cargarTiempos` + `SistemaBase` |
| **Unicidad por dueño** | `Set<String> ruts`; en `agregar`, si ya está → omitir | `SistemaBase.agregar` |
| **Filtros dentro del Visitor** | `if (asientos>6)`, `if (ton<2)` dentro de `visitar(...)` (sin `instanceof`) | `GananciaVisitor` |

## ⚠️ Trampa confirmada — "patente con más letras"

El enunciado dice "más **letras**", pero el ejemplo oficial empareja `XY12345` y `AUX3993` → solo cuadra comparando **largo total** (7=7), no letras alfabéticas (2≠3). La solución usa `length()`. **Pregunta al profe el día de la prueba** o maneja ambos; ténlo identificado para no perder ese punto.

## Plan de preparación (hasta tu prueba)

1. **Hoy:** estudia `eclipse_estacionamiento/` entero — entiende cada clase y por qué.
2. **Recréalo de memoria** en Eclipse, de cero, sin mirar. Compila, corre, compara con la salida del README. Repite hasta <30 min. Andamio de recall: **`esqueleto-recuperativo.md`** (las 14 clases con firmas y cuerpos en blanco, en orden de tipeo).
3. **Dibuja su diagrama de clases en papel** — ya está resuelto en ASCII en **`diagrama-estacionamiento.md`** (cópialo a mano hasta memorizarlo). Incluye: Visitor (las 2 dependencias), herencia de Vehiculo, `SistemaBase`◁`Normal`/`Alternativo`, los 2 Factory.
4. **Varía el dominio**: rehazlo cambiando "vehículos" por otra cosa (productos, animales) manteniendo las 4 mecánicas. Eso prueba que dominas el patrón, no el ejemplo. Mock listo: `mocks/mock-recuperativo-bodegas.md` (+ solución `eclipse_bodegas`).
4b. **Practica agregar un tipo nuevo** (el enunciado lo pide): ver `extensibilidad-visitor.md` — qué tocar + el gotcha del `import` + el trade-off del Visitor.
5. **Repasa** `examen-real-analisis.md` (convenciones: coma, List, I/O en App, javadoc) y `dia-de-prueba.md` (plan de 3 h).
5b. **Lee `recuperativo-casos-borde.md`** — las 10 trampas específicas de este problema (patente "más letras", moto sin minutos, orden acumular→política, etc.) para no perder puntos tontos.
6. **Duerme** la noche anterior.

## Checklist de entrega

- [ ] Visitor (double dispatch, sin `instanceof`) para las consultas.
- [ ] Factory de tipos + (si aplica) Factory de Sistemas.
- [ ] Herencia + clase `Sistema`.
- [ ] Join de archivos + acumulación + unicidad por dueño.
- [ ] I/O solo en App · `List` · `split(",")` · sin ciclos anidados.
- [ ] **javadoc** en operaciones del Sistema.
- [ ] Diagrama de clases en papel CON NOMBRE.
- [ ] Export .zip a Campus Virtual.

> Tienes el examen recuperativo real entero resuelto y verificado. La nota sale de recrearlo de memoria + dibujar su diagrama. A practicar.
