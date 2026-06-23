# aprendizaje/ — Sistema 90 días para top 1% en POO + Patrones

## 🎯 TU PRÓXIMA PRUEBA = EXAMEN RECUPERATIVO — EMPIEZA AQUÍ

> Es el **Examen Recuperativo / Recalificación** (Estacionamiento UCN). Prep específica: **`examen-recuperativo.md`** + solución completa verificada en `../ejercicios/Nivel9_Integracion/eclipse_estacionamiento/`. Mecánicas nuevas: **Factory de Sistemas** (2 variantes), **join 2 archivos + acumular**, **unicidad por dueño**, filtros en Visitor. Lee eso primero.

---

## (Referencia previa) Prueba 2 estándar — EMPIEZA AQUÍ

> **LEE PRIMERO `examen-real-analisis.md`** — análisis de las 2 Pruebas 2 REALES del curso. Corrige supuestos que cuestan puntos: CSV con **coma**, `List` permitido, **I/O solo en App**, sin gets/sets de más, **Visitor = obligatorio**. Molde fiel resuelto: `../ejercicios/Nivel9_Integracion/eclipse_jurassic/` (examen 2024).
>
> **EL LUNES, lee `dia-de-prueba.md`** — plan de las 3 horas: orden (ruteo → diagrama en papel → sistema), reparto de tiempo, árbol de decisión de patrón, checklist y protocolo anti-pánico.

Modo emergencia, fin de semana. Lee en este orden:
1. **`cram-fin-de-semana.md`** — plan hora a hora viernes→lunes.
2. **`plantilla-prueba2.md`** + **`ejercicios/Nivel9_Integracion/Ejercicio72_Plantilla_Minima.java`** — el esqueleto que memorizas.
3. **`chuleta-mental.md`** — lo que llevas en la cabeza a la prueba.
4. Drills: estudia `Nivel9/Ejercicio62,63,68` → reescríbelos en frío → sienta los mocks de `mocks/` (biblioteca, RPG, aerolínea, restaurante, banco-b con twist). Registra en `drills-cronometrados.md`.
5. **`twists-prueba2.md`** — las 12 variaciones típicas (filtro, top-N, validación, menú, join…) y cómo resolver cada una en el esqueleto.
6. **`ruteo-guia.md`** — Problema 1 (≈30% nota): cómo trazar código a mano, Swing (BorderLayout/BoxLayout), Singleton/Factory, con el ruteo real 2024 RESUELTO.
7. **`diagrama-clases-guia.md`** — el diagrama EN PAPEL (15-20% nota): notación UML, visibilidad, relaciones, con los diagramas de Jurassic y Hotel resueltos en ASCII.
6. **`eclipse-guia.md`** — recrear de cero en Eclipse: setup, paquetes, atajos que multiplican (Generate constructor/getters/toString), gotchas. **Moldes en paquetes:** `../ejercicios/Nivel9_Integracion/eclipse_banco` (2 patrones) y `eclipse_misiones` (3 patrones).

**Dormir 8 h el domingo.** El plan 90 días (abajo) es para DESPUÉS de esta prueba.

---

Kit completo, neuro-optimizado (active recall · spaced repetition · interleaving · Feynman). Objetivo: **aprobar Prueba 1 + Prueba 2 a nivel top 1% en 90 días** (6+ h/día, desde OOP básico).

## Empieza aquí (orden)

1. **`blueprint-90dias.md`** — el sistema: motor diario de 6 h, 4 pilares, 5 fases con gates, rúbrica top-1%, reglas no negociables. **Léelo primero.**
2. **`diagnostico.md`** — autotest en frío (Día 1) → te dice en qué fase empezar.
3. **`calendario.md`** — plan día a día (D1–30 detallado, D31–90 por fase). Tu lista de ejecución.
4. **`patrones-guia.md`** — cheat-sheet de Singleton/Factory/Strategy/Visitor en el idioma del curso. Para Feynman + recall.
5. **`teoria.md`** — banco Q&A conceptual (OOP, SOLID, patrones) para las secciones de teoría.
6. **`flashcards.md`** — mazo SRS (intervalos 1·3·7·16·35). Repaso diario.
7. **`error-log.md`** — cada bug → causa raíz + flashcard.
8. **`mocks/`** — exámenes simulados cronometrados (`mock-prueba1.md`, `mock-prueba2.md`) con rúbrica.

## Banco de ejercicios (en `../ejercicios/`)

| Nivel | Tema | Estado |
|---|---|---|
| `Nivel1–6` | Prueba 1: fundamentos → herencia → composición → archivos → menús → exámenes | enunciados (resuélvelos tú) |
| `Nivel7_Interfaces_Arquitectura` | interfaces, `ISistema`/`Impl`, estructuras sobre arreglo fijo | 4 resueltos + 10 enunciados |
| `Nivel8_Patrones` | Singleton · Factory · Strategy · Visitor (varios dominios) | 13 resueltos + 24 enunciados |
| `Nivel9_Integracion` | Prueba 2 real: patrones combinados + lectura de archivo, por capas | 3 resueltos (banco, misiones, zoo) |

Los **resueltos** compilan y corren (JDK 21), salida verificada contra el header. Idioma verificado vs `Claptzzz/Ayudantias-POO`.

## El bucle diario (resumen)

```
R recall en blanco (25) → A construir nuevo (80) → B exam-sim (90)
→ C drills interleaved (75) → D crear + Feynman (60) → E consolidar/SRS (30)
```

## Regla madre

≥80% del tiempo ACTIVO (construir/recuperar/enseñar). Compila + corre + compara CADA ejercicio. Cada bug → flashcard. Dormir 7–8 h. **No avanzar sin pasar el gate de la fase.**

## Próximo paso real

Dame las **fechas reales** de tu Prueba 1 y Prueba 2 → re-alineo `calendario.md` y las fases del blueprint a esas fechas.
