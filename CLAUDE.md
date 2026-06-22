# p1-POO — Instrucciones del proyecto

Repo de estudio de Programación Orientada a Objetos (Java). Preparación de pruebas con ejercicios progresivos por niveles + PDFs de pruebas anteriores.

## Prioridad del proyecto

- **Activo:** `ejercicios/` (Nivel 0 → 9, dificultad creciente) + `aprendizaje/` (sistema de estudio: blueprint 90d, cram, plantillas, mocks + soluciones).
- **Referencia:** PDFs en root (`Prueba 1 - POO.pdf`, `Prueba R - POO.pdf`, `Prueba1.pdf`, `Prueba1R.pdf`, `Prueba_1_POO_*.pdf`, `libro-poo-v20231023.pdf`), `EjemploDeEjecucion.txt`, `piezas.txt`.
- **Código nuevo por defecto:** dentro del nivel correspondiente en `ejercicios/Nivel{N}_*/`. No mezclar niveles.
- **Pausado:** ninguno.

## Stack

- **Lenguaje:** Java (sin build tool — `javac` + `java` directo).
- **Sin dependencias externas.** Solo JDK estándar (`Scanner`, arreglos fijos, `String.split`).
- **Sin frameworks, sin DB, sin red, sin deploy.**
- **Estructura:**
  - `ejercicios/Nivel0_OOP_Basico/` — ejemplos RESUELTOS de arranque (clase, encapsulación, static, herencia, polimorfismo).
  - `ejercicios/Nivel1_Fundamentos/` — clase, atributos, static, arreglos fijos.
  - `ejercicios/Nivel2_Herencia/` — `abstract`, `override`, polimorfismo.
  - `ejercicios/Nivel3_Composicion/` — objetos en objetos, grid 2D, movimiento N/S/E/O.
  - `ejercicios/Nivel4_Lectura_Archivos/` — `Scanner`, CSV, header, bloques.
  - `ejercicios/Nivel5_Menus_CLI/` — `while + switch`, validación, reportes.
  - `ejercicios/Nivel6_Examenes_Completos/` — sistemas tipo prueba real.
  - `ejercicios/Nivel7_Interfaces_Arquitectura/` — interfaces, `ISistema`/`Impl`, programar-contra-interfaz, estructuras sobre arreglo fijo.
  - `ejercicios/Nivel8_Patrones/` — Singleton, Factory, Strategy, Visitor (resueltos + enunciados).
  - `ejercicios/Nivel9_Integracion/` — Prueba 2 real: patrones combinados + lectura de archivo por capas (16 sistemas resueltos).
  - `aprendizaje/` — blueprint 90d, calendario, cram, plantilla/chuleta, teoría, flashcards, error-log, twists, `mocks/` + `mocks/soluciones/`.

## Convenciones (reglas reales de prueba)

- Atributos `private`. Getters solo donde necesario.
- Arreglos de tamaño fijo. NO `ArrayList` salvo permiso explícito del enunciado.
- **Sin loops anidados.** Si búsqueda dentro de loop → extraer método.
- Cada tipo polimórfico "sabe" sus reglas. Nada de `instanceof` en padre.
- `toString()` en toda clase modelo.
- Validaciones al insertar (capacidad, duplicados, máximos).
- Un archivo `.java` por ejercicio. Class pública = nombre del archivo.

## Comandos

```bash
cd ejercicios/Nivel1_Fundamentos
javac Ejercicio01_Persona.java
java Ejercicio01_Persona
```

Compilación múltiple del nivel:

```bash
cd ejercicios/Nivel{N}_*
javac *.java
```

No hay test runner — verificación = comparar `stdout` contra "salida esperada" del enunciado en el header del `.java`.

## Bitácora obligatoria

`bitacora.md` en root es el único doc de contexto durable del proyecto. Se actualiza:

- Final de sesión.
- Después de terminar un ejercicio (compila + corre + salida coincide).
- Después de un cambio significativo (refactor, descubrimiento, gotcha nuevo).

Formato: fecha + nivel/ejercicio + qué se hizo + qué falta + lecciones. No duplicar contenido de Obsidian; bitácora = log cronológico del repo, vault = conocimiento transversal.

## Ciclo de cierre obligatorio

Orden fijo, sin pedir confirmación, cuando se completa feature/fix/refactor visible:

1. **Actualizar `bitacora.md`** — entrada con fecha + qué se hizo.
2. **Verificar** — `javac *.java` en el nivel tocado + `java <Ejercicio>` y comparar salida esperada. No claim "done" sin output verificado.
3. **Commit** Conventional Commits (`feat:`, `fix:`, `refactor:`, `docs:`, `chore:`) con `Co-Authored-By: Claude <noreply@anthropic.com>`.
4. **Push** a `master`.
5. **Deploy** — N/A en este repo.
6. **Segunda pasada bitácora** — confirmar commit SHA + estado final.

NO aplica a: WIP, lectura/exploración pura, debug sin cambios. Sí aplica a: terminar un ejercicio, agregar nivel, corregir bug en código existente.

## Workflow

- **Plan mode** para tareas de 3+ pasos o ejercicios de Nivel 5/6.
- **Subagentes** para research paralelo (leer múltiples PDFs/ejemplos a la vez).
- **Verificación antes de done** — compilar + ejecutar + comparar salida. No basta con "se ve bien".
- **Fix root cause, no parches** — si un test de salida falla, entender por qué; no ajustar `println` para que "calce".

## Core principles

- **Simplicity first** — usa la construcción más simple que cumpla el enunciado. No `Stream` si un `for` clásico basta.
- **No laziness** — escribe `toString()`, validaciones, mensajes de error completos. Las pruebas reales los exigen.
- **Minimal impact** — un cambio = un ejercicio. No tocar otros niveles "de paso".

## Git

- Branch `master`. **Sin remoto configurado** todavía. Si se va a `push`, primero `git remote add origin <url>`.
- `.gitignore` cubre `*.class`, `bin/`, `out/`, `target/`, IDE dirs. PDFs y `*.txt` SÍ se trackean (material de estudio).
- Commits Conventional. Co-Authored-By Claude.

## CLI / Tooling

- Lee archivos antes de editar; no re-leer salvo cambio.
- Skip files >100KB salvo necesario (los PDFs grandes — abrir solo el rango de páginas que toca con `pages` en `Read`).
- Prefer CLI directo (`gh`, `git`, `javac`, `java`) sobre MCP equivalents.
- Si Obsidian corre → preferir `obsidian` CLI sobre filesystem para tocar el vault (`obsidian read file="..."`, `obsidian search query="..."`, `obsidian append file="..." content="..."`). Filesystem fallback si Obsidian off.
- Si `qmd` está instalado → `qmd query "..."` antes de leer notas del vault para búsqueda semántica.
- Errores: cita el mensaje exacto del compilador, root cause, fix una vez.
- Output: sin saludos/recaps/sign-offs, code blocks con `language tag`, edits solo líneas cambiadas.
- Accuracy: nunca adivinar APIs/flags/nombres de clase — leer código o JDK docs.

---

## Obsidian Mind Vault — segundo cerebro compartido

Path: `C:\Users\Administrator\Documents\obsidian-mind\`

### Mapa

- `brain/Gotchas.md` — trampas reusables entre proyectos.
- `brain/Patterns.md` — patrones de diseño/código con ≥2 usos.
- `brain/Key Decisions.md` — decisiones irreversibles o de alto costo de revertir.
- `brain/North Star.md` — visión/prioridad global.
- `brain/Skills.md` — capacidades acumuladas.
- `brain/Memories.md` — anclas personales.
- `reference/p1-POO Architecture.md` — snapshot estructural del repo.
- `work/active/` — features/ejercicios en curso.
- `work/archive/` — features cerrados.
- `work/incidents/` — incidentes/bloqueos.

### Protocolo inicio de sesión

1. Leer `brain/Gotchas.md` filtrando `## p1-POO — *`.
2. Leer `brain/Key Decisions.md` si toca arquitectura/estructura del repo.
3. Leer `work/active/<ejercicio>.md` si se continúa un ejercicio abierto.

### Protocolo cierre de sesión (APPEND, no sobrescribir)

- Trampas nuevas → `brain/Gotchas.md` bajo `## p1-POO — <tema>`.
- Decisiones irreversibles (estructura niveles, convención naming) → `brain/Key Decisions.md`.
- Patrones con ≥2 usos (validación, polimorfismo "sabe-si-puede") → `brain/Patterns.md`.
- Ejercicios abiertos → `work/active/p1-POO-<ejercicio>.md`.
- Cambios estructurales → `reference/p1-POO Architecture.md`.

### Formato

Caveman comprimido. Bullet/línea, sin artículos, `X → Y` para causalidad, abreviaciones (DB/cfg/fn/impl), errores exactos en backticks.

Ejemplo:

```
## p1-POO — Nivel 2 Herencia
- `instanceof` en padre → acoplamiento → mover lógica a subclase con método abstracto.
- `cannot find symbol` al compilar → falta `javac *.java`, no archivo individual.
```

### Reglas

- **APPEND, no sobrescribir.** Vault es log inmutable salvo corrección de error.
- Header `## p1-POO — <tema>` separa contextos entre proyectos del vault compartido.
- **Verificar antes de citar** — vault puede estar stale; releer fuente si la entrada tiene >30 días o si se va a actuar sobre ella.
- No duplicar bitácora del repo. Vault = transversal, bitácora = cronológica del proyecto.
- Paths con espacios → siempre entre comillas dobles.
