# Blueprint 90 días — POO Java + Patrones · Top 1% / aprobar pruebas

> Motor de aprendizaje neuro-optimizado. 6+ h/día. Inicio desde OOP básico. Meta: **aprobar Prueba 1 + Prueba 2 (y Reca) del curso, nivel top 1%.**
> Hoy = **2026-06-19** · Día 90 ≈ **2026-09-17**.

---

## 0. Por qué esto funciona (la ciencia, en 6 líneas)

- **Active recall** (testing effect) > releer. Recuperar de memoria *fija* la memoria. Releer = ilusión de saber.
- **Spaced repetition** (spacing effect): repasar en intervalos crecientes vence la curva del olvido con mínimo tiempo.
- **Interleaving**: mezclar tipos de problema entrena *elegir* la herramienta correcta — exactamente lo que evalúa una prueba.
- **Feynman**: enseñar en voz alta expone los huecos que el "me suena" esconde.
- **Deliberate practice**: trabajar al borde de tu capacidad + feedback inmediato (compila+corre+compara). Sin feedback no hay mejora.
- **Generation + error-driven**: predecir la salida antes de correr, y convertir cada bug en flashcard. El error es el dato más valioso.

Regla madre: **≥80% del tiempo ACTIVO** (construir/recuperar/enseñar). Lectura pasiva ≤20%.

---

## 1. Los 4 pilares, operacionalizados

| Pilar | Qué haces concretamente | Dónde en el día |
|---|---|---|
| Active recall | Página en blanco: reconstruir concepto/código SIN mirar. Luego comparar. | Bloque R, B, C |
| Spaced repetition | Mazo SRS (`flashcards.md`). Intervalos 1·3·7·16·35 días. Fallo → reinicia. | Bloque R + E |
| Interleaving | Sets mixtos: Factory + Visitor + herencia + archivos en la misma sesión, orden aleatorio. | Bloque C, viernes mixto |
| Feynman | Explicar en voz alta a un "novato imaginario". Donde te trabas = hueco → re-estudiar. | Bloque D |

Dos tipos de tarjeta SRS:
- **Declarativa** (qué/por qué): "Visitor resuelve → agregar operaciones a una jerarquía estable sin tocar las clases, vía double dispatch."
- **Procedural** (construir): "Escribe Factory de Cuenta{Ahorro,Corriente,Empresarial} desde un String tipo." → re-derivar cronometrado.

---

## 2. Motor diario (6 h foco, ~7 h reloj)

Bloques fijos. Ritual = automatismo = no gastar voluntad decidiendo.

| # | Bloque | Min | Qué | Técnica |
|---|---|---|---|---|
| R | Retrieval warmup | 25 | Brain-dump en blanco de ayer + tarjetas vencidas. SIN apuntes. | recall + spaced |
| — | break | 10 | moverse, sin pantalla | — |
| A | Acquire (nuevo) | 80 | 1 concepto/patrón nuevo: leer fuente → construir de cero → compilar/correr/comparar. Predice salida antes de correr. | deliberate + generation |
| — | break | 15 | — | — |
| B | Build / exam-sim | 90 | 1 problema de prueba pasada o sistema por capas completo. Cronometrado, libro cerrado. | recall bajo presión |
| — | almuerzo | 45 | — | — |
| C | Drills interleaved | 75 | 5–7 problemas cortos MEZCLANDO todos los temas vistos. Orden aleatorio, cada uno cronometrado. | interleaving |
| — | break | 10 | — | — |
| D | Crear + Feynman | 60 | Escribe TUS variantes de ejercicio + enséñalo en voz alta. Anota huecos. | generation + Feynman |
| E | Consolidar | 30 | Cada error de hoy → tarjeta. Actualiza error-log. Planifica objetivos de mañana. Marca milestone. | spaced + reflexión |

**Total foco = 360 min.** Días con 6+ h: añade stretch — otra exam-sim, leer ayudantías del repo remoto, o diagramar (dual coding).

**Semana:** 6 días motor + **Día 7 ligero (~3 h)**: 1 mock cronometrado + repaso de error-log. El descanso *consolida* — no es opcional para ir 10x.

---

## 3. Arco de 90 días (mapeado a TU curso)

> Material: `ejercicios/` local (Prueba 1) · repo remoto `Claptzzz/Ayudantias-POO` (ayudantías + `Material Pruebas Pasadas/`) · nuevos `Nivel7/8` (interfaces + patrones).

| Fase | Días | Foco | Material | Gate (no avanzar sin pasarlo) |
|---|---|---|---|---|
| **0 — Instalar método + átomos OOP** | 1–5 | clase/objeto/encapsulación/constructor/`this`/`static`, arreglos fijos, `toString`, fluidez `javac`/`java`. Montar SRS + error-log + ritual. | Nivel1 + diagnóstico: 1 Prueba 1 pasada EN FRÍO → mapa de huecos. | Compilar/correr 5 clases base sin ayuda. |
| **1 — Dominar Prueba 1** | 6–25 | herencia/`abstract`/polimorfismo ("sabe-si-puede"), composición/grids/movimiento, lectura archivos (Scanner/CSV/headers/bloques), menús CLI/validación. | Nivel1–5 local + remoto *Ayudantías Primera Prueba* + PDFs Prueba 1. | **D25: 2 Prueba-1 pasadas ≥90% cronometradas.** |
| **2 — Interfaces + arquitectura** | 26–32 | interfaces, `ISistema`/`SistemaImpl`, capas `dominio`/`logica`, programar-contra-interfaz, intro SOLID. | Nivel7 (nuevo) + remoto Ayudantía 06/07. | **D32: armar un `ISistema`/`Impl` limpio en frío.** |
| **3 — Patrones (uno a uno → interleaved)** | 33–60 | Singleton (33–37) · Factory (38–44) · Strategy (45–51) · **Visitor (52–60, el duro)**. Cada uno: construir en frío → Feynman → mezclar con previos. | Nivel8 (nuevo) + remoto Ayudantía 08/09/11 + `flashcards.md`. | Cada patrón: construir de cero < tiempo objetivo, sin mirar. |
| **4 — Integración + sim Prueba 2** | 61–75 | combinar patrones en sistemas por capas (banco = Factory+Visitor; misiones = Factory+Strategy+Visitor). | remoto *Ayudantías Segunda Prueba* + `Material Pruebas Pasadas/Segundas Pruebas`. | **D75: 2 Prueba-2 pasadas ≥90% cronometradas.** |
| **5 — Sobre-aprender + taper + anti-Reca** | 76–90 | interleaving de TODO el curso, mock cronometrado cada 2–3 días, cerrar huecos del error-log, Feynman capstone (enseñar el curso completo). Taper suave antes de fecha real. | TODAS las pruebas pasadas incl. `Recas/`. | **Prueba top-1% (abajo).** |

**Anclar fechas reales:** dame las fechas de Prueba 1 y Prueba 2 del curso y re-alineo las fases (P1-mastery cae *antes* de la Prueba 1; patrones *antes* de la Prueba 2). El arco actual asume P1 ~semana 4–5, P2 ~semana 10–11 — típico.

---

## 4. SRS — calendario concreto

- Intervalos por tarjeta: **1 → 3 → 7 → 16 → 35 días**. Acierto = avanza. Fallo = vuelve a 1.
- Diario en bloque R: todas las tarjetas "vencidas hoy".
- Procedural (construir patrón) cuenta como acierto **solo si compila + salida correcta + bajo tiempo**.
- Archivo: `aprendizaje/flashcards.md` (sembrado con OOP + 4 patrones). Agregar tarjeta por cada bug (bloque E).

---

## 5. Protocolo de prueba pasada (lo que da el top 1%)

1. **En frío, cronometrado**, libro cerrado, como la prueba real.
2. Al terminar: autocorrige contra "salida esperada"/pauta. % honesto.
3. Cada fallo → 3 cosas: (a) tarjeta SRS, (b) línea en error-log con *causa raíz*, (c) re-hacer ESE sub-problema al día siguiente en frío.
4. Repetir la misma prueba 7 días después. Meta: ≥90% sin titubear.
5. Nunca ajustar el `println` para que "calce" — entender por qué falló.

Error-log = `aprendizaje/error-log.md` (crear día 1). Formato: `fecha · tema · error exacto · causa raíz · fix`.

---

## 6. Definición medible de "top 1%" (tu rúbrica de salida)

- [ ] Construir **en frío, sin referencia, bajo tiempo**: Singleton, Factory, Strategy, Visitor.
- [ ] Armar un sistema por capas `dominio`/`logica` con interfaz + Impl desde un enunciado nuevo.
- [ ] ≥90% en CADA prueba pasada bajo tiempo de examen.
- [ ] Enseñar cada concepto en <3 min sin apuntes (pasa Feynman).
- [ ] Error-log: cero errores recurrentes en las últimas 2 semanas.

---

## 7. Reglas no negociables (si no, no es 10x)

- **Dormir 7–8 h.** El sueño consolida la memoria; recortarlo borra el día. Prioridad #1.
- Breaks reales (moverse, sin pantalla).
- **Compilar + correr + comparar CADA ejercicio.** "Se ve bien" no existe.
- **Cada bug → flashcard.**
- ≥80% activo, ≤20% lectura pasiva.
- Convenciones del curso siempre: atributos `private`, arreglos fijos (no `ArrayList` salvo permiso), **sin loops anidados** (extraer método), cada tipo "sabe" sus reglas (nada de `instanceof` en el padre), `toString()` en todo modelo, validar al insertar.

---

## 8. Banco de ejercicios — estado y rollout

- **Existe (Prueba 1):** `ejercicios/Nivel1–6` (48 ejercicios).
- **Nuevo (Prueba 2):** `ejercicios/Nivel7_Interfaces_Arquitectura/` + `ejercicios/Nivel8_Patrones/` — READMEs con decenas de enunciados + referencias resueltas compiladas (Singleton, Factory, Strategy, Visitor) en el idioma exacto del curso.
- **Cola (siguientes lotes):** ver `tasks/todo.md`. Se generan por fase, no de golpe (drip > dump).

---

## 9. Arranque — qué haces HOY (Día 1)

1. Crear `aprendizaje/error-log.md` (vacío con encabezado).
2. Montar ritual: bloquear los 6 bloques en el calendario.
3. Diagnóstico: abrir 1 PDF de Prueba 1 pasada, resolver EN FRÍO 45 min → primer mapa de huecos.
4. Bloque A: `ejercicios/Nivel1_Fundamentos/Ejercicio01_Persona.java` — leer enunciado, construir, compilar, correr, comparar.
5. Bloque E: primeras tarjetas en `flashcards.md`, primeros errores en `error-log.md`.

> Manténte honesto en los gates. Avanzar sin dominar = construir sobre arena. La velocidad sale del dominio, no del apuro.
