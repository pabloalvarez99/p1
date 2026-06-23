# Recuperativo — trampas y casos borde (dónde se pierden puntos)

> Específico del problema Estacionamiento UCN (tu examen). No es el checklist (eso está en `examen-recuperativo.md`); son los detalles sutiles que cuestan puntos bajo presión. Cada uno verificado contra la solución `eclipse_estacionamiento`.

## 1. "Patente con más letras" — ambiguo en el enunciado
El enunciado dice "más **letras**", pero el ejemplo oficial empareja `XY12345` (2 letras) y `AUX3993` (3 letras) → solo cuadra comparando **largo total** (7 = 7). La solución usa `length()`.
→ **El día de la prueba pregunta al profe.** Si exige letras alfabéticas, cambia a contar `Character.isLetter`. Tener identificado los dos caminos = no congelarte.

## 2. Moto NO usa minutos (y en tu examen, Estándar tampoco)
Fórmula moto = `10 · cilindrada`. Sin `minutos`. Error típico: meter `minutos` por inercia → total mal.
→ Revisa cada fórmula: ¿usa minutos o no? (Auto/Camión sí; Moto no.)

## 3. Orden: acumular TODO, después aplicar política
Si una patente se repite, primero **sumas** todos sus minutos; recién entonces el sistema alternativo decide si `<10 → 0`. Si aplicas el umbral por línea, te equivocas.
→ Flujo correcto: `cargarVehiculos` → `cargarTiempos` (acumula) → `aplicarPolitica` → consultas.

## 4. El sistema alternativo afecta income Y listado
En la alternativa, los minutos ajustados (0 si `<10`) se usan en los cálculos **y** se muestran en la lista (el ejemplo muestra `0 minutos`). No es solo para el cálculo.
→ Por eso conviene ajustar los minutos del vehículo (no calcular aparte).

## 5. Unicidad por dueño: al AGREGAR, no después
"Un dueño = un vehículo": si el `rut` ya tiene vehículo, **omites el nuevo al leerlo** (no lo agregas). El segundo vehículo no existe para nada (ni para sus minutos en estacionamiento.txt).
→ `Set<String> ruts`; chequea en `agregar`, antes de guardar.

## 6. Camión: kilos → toneladas
La característica viene en **kilos** pero la fórmula usa **toneladas**. `ton = kilos / 1000`. El umbral `>= 2 toneladas` se evalúa sobre toneladas.
→ Olvidar la conversión = clasificas mal el camión (formula /3 vs /4) y el filtro `<2 ton`.

## 7. Empates en "más largo": mostrar TODOS
Si varias patentes comparten el largo máximo, se imprimen todas (separadas por espacio). No solo la primera.
→ Visitor que mantiene `maxLargo` + lista; al encontrar uno mayor limpia la lista, al empatar agrega.

## 8. Patente en estacionamiento.txt sin vehículo
Si llega un tiempo para una patente que no existe (p. ej. la del vehículo omitido por unicidad), simplemente se ignora.
→ `buscarPorPatente` devuelve `null` → no hacer nada (no `NullPointer`).

## 9. Filtros DENTRO del visitar (no `instanceof`, no en App)
"Autos con >6 asientos" y "camiones <2 ton" se filtran dentro de `visitar(Auto)` / `visitar(Camion)`. La App no filtra; el Visitor sí, por tipo.
→ Mantiene el cálculo en el dominio y respeta "I/O solo en App".

## 10. Detalles que el corrector mira
- CSV con **coma** (no `;`).
- `List` permitido. I/O solo en App. **javadoc** en operaciones del Sistema.
- Sin ciclos anidados (extrae `buscarPorPatente`).
- Diagrama en papel CON NOMBRE. Export **.zip** (Archive File).

## Mini-simulacro mental (sin escribir)
Antes de codear, responde en 1 min: ¿qué clases? ¿qué Visitor(s)? ¿la política del alternativo afecta qué? ¿qué fórmulas usan minutos? Si lo respondes sin dudar, el código fluye.
