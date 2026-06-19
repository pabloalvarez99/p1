# ⚠️ CRAM Prueba 2 — Viernes → Lunes (PLAN DE EMERGENCIA)

> **Prueba: LUNES 2026-06-22.** Hoy viernes 19. Tienes **viernes-tarde + sábado + domingo**.
> Objetivo realista: **APROBAR** (el plan 90 días queda para después — esto es triage).
> Asunción: **Prueba 2** = interfaces + capas `dominio`/`logica` + Factory/Strategy/Visitor/Singleton + leer archivo. (Si al confirmar es P1 → §Plan B abajo.)

## Regla de oro del cram (48 h)

- **Recuperar > releer.** Construir el esqueleto a mano hasta que salga solo.
- **Repetición masiva** del mismo esqueleto, no temas nuevos infinitos.
- **DORMIR domingo 8 h.** La memoria se consolida durmiendo. Trasnochar = peor nota. No negociable.
- Cada error → anótalo (`error-log.md`) y re-hazlo en frío al rato.

---

## VIERNES noche (hoy, ~3–4 h) — TRIAGE + primer esqueleto

| Tiempo | Qué |
|---|---|
| 0:00–0:30 | **Confirma scope.** Abre tus PDFs de prueba pasada (`Material Pruebas Pasadas/Segundas Pruebas`). ¿Qué patrones y qué formato de archivo aparecen? |
| 0:30–1:30 | **Estudia los 3 sistemas resueltos:** `ejercicios/Nivel9_Integracion/Ejercicio62` (banco), `63` (misiones), `68` (zoo). Entiende el **esqueleto común**. |
| 1:30–2:00 | Lee `patrones-guia.md` + `plantilla-prueba2.md`. |
| 2:00–3:00 | **Escribe el esqueleto EN BLANCO** (sin mirar `plantilla-prueba2.md`). Compila. Compara. Repite 1 vez. |
| — | **A DORMIR.** No trasnochar. |

## SÁBADO (~7–8 h) — AUTOMATIZAR

| Bloque | Min | Qué |
|---|---|---|
| 1 | 90 | **Patrones aislados en frío, cronometrado** (repite hasta meta): Singleton ≤6m · Factory ≤8m · Strategy ≤8m · Visitor ≤12m. Registra en `drills-cronometrados.md`. |
| 2 | 60 | **Sistema completo #1 (banco)** desde archivo vacío, ~45m. Compila/corre/compara con `Ejercicio62`. |
| — | 45 | almuerzo |
| 3 | 75 | **Sistema completo #2 (misiones o zoo)** desde cero. Compila/compara. |
| 4 | 90 | **MOCK completo:** `mocks/mock-prueba2.md` (Biblioteca) EN FRÍO, 90 min, libro cerrado. Autocorrige con rúbrica. |
| 5 | 45 | Feynman (enseña cada patrón en voz alta) + error-log + re-drill lo peor. |
| — | — | **DORMIR 8 h.** |

## DOMINGO (~7 h) — SIMULAR + CONSOLIDAR

| Bloque | Min | Qué |
|---|---|---|
| AM | 90 | **MOCK #2:** `mocks/mock-prueba2-rpg.md` EN FRÍO, 90 min. Autocorrige. |
| Mid | 90 | Re-drill las 3 cosas más débiles del error-log. **Reescribe el esqueleto en blanco 2x.** |
| PM | 90 | Una **prueba pasada real (PDF)** bajo condiciones de examen. |
| Repaso | 60 | `teoria.md` Q14–Q23 + `chuleta-mental.md` + tabla de decisión de `patrones-guia.md`. |
| Noche | TAPER | **Nada nuevo después de las 20:00.** Relee `chuleta-mental.md`. **DORMIR 8 h** (clave para la nota). |

## LUNES (mañana de prueba)

1. **Calienta la mano:** escribe el esqueleto en blanco UNA vez (~10 min).
2. Relee `chuleta-mental.md` (5 min). Come. Llega con tiempo.
3. **En la prueba:** lee enunciado → identifica patrones (tabla decisión) → escribe esqueleto → llena el dominio → prueba con los datos dados → corre el checklist de reglas.

## Checklist antes de entregar

- [ ] atributos `private`
- [ ] arreglos fijos (no `ArrayList` salvo permiso)
- [ ] sin loops anidados (búsqueda → método extraído)
- [ ] sin `instanceof` en el padre (polimorfismo / Visitor)
- [ ] `toString()` en cada clase modelo
- [ ] validar al insertar (capacidad, duplicados)
- [ ] Factory con `default -> throw`
- [ ] Visitor: `aceptar(v)` → `v.visitar(this)`
- [ ] programar contra la interfaz (`ISistema s = new SistemaImpl()`)

---

## Plan B — si la prueba resulta ser Prueba 1

Foco: herencia/`abstract`/polimorfismo + composición + leer archivo + menú CLI. **Sin patrones.**
Material: repasa `Nivel0`, practica `Nivel1–5` en frío, sienta `mocks/mock-prueba1.md` cronometrado. Mismo ritmo (construir en frío → mock → dormir).

> Lo que más sube la nota este fin de semana: poder escribir el **esqueleto por capas con un patrón** sin pensar. Todo lo demás es rellenar el dominio.
