# Calendario Día 1–30 (ejecutable) — Fases 0→2

> Cada día = motor de 6 h (R/A/B/C/D/E, ver `blueprint-90dias.md`). Aquí el FOCO + archivos + meta de recall en frío.
> Día 1 = 2026-06-19. Días 7/14/21/28 = **ligeros** (mock + repaso, ~3 h).
> "Meta recall" = lo que debes poder hacer SIN mirar al terminar el día.

## Fase 0 — Instalar método + átomos OOP (D1–5)

| Día | Foco | Archivos / material | Meta recall (en frío) |
|---|---|---|---|
| 1 | Setup + diagnóstico | `diagnostico.md` (en frío), arrancar `flashcards.md` + `error-log.md`, `Nivel1/01-02` | Clase `Persona` con `private`+`toString` en <6 min |
| 2 | Encapsulación, ctor, `this`, arreglos fijos | `Nivel1/03-06` | Clase con arreglo fijo + validación de capacidad |
| 3 | `static` + búsqueda sin duplicados | `Nivel1/05,07,08` | Contador static; `buscar`/`eliminar` con método extraído |
| 4 | Matriz 2D + estadísticas (delegar loops) | `Nivel1/31,32,33` | Recorrer matriz sin loop anidado; insertar ordenado + binaria |
| 5 | Repaso Fase 0 + mini-mock | re-hacer 2 ejercicios en frío | Cualquier clase modelo + arreglo en <8 min |

## Fase 1 — Dominar Prueba 1 (D6–25)

| Día | Foco | Archivos / material | Meta recall (en frío) |
|---|---|---|---|
| 6 | Herencia + `abstract` | `Nivel2/09,10` | Jerarquía `abstract` + `toString` |
| 7 *(ligero)* | Mock herencia + flashcards | repaso D1–6 | — |
| 8 | Polimorfismo + "sabe-si-puede" | `Nivel2/11,12` | Arreglo heterogéneo, cálculo polimórfico, **sin `instanceof`** |
| 9 | Dos jerarquías + reporte por tipo | `Nivel2/13,34` | Reporte por tipo sin `instanceof` |
| 10 | Heterogéneos + pago abstracto | `Nivel2/35,36` | Top-N por valor; boleta agregando heterogéneos |
| 11 | Composición básica | `Nivel3/14,15` | Objeto con arreglo de hijos (Familia/Terreno) |
| 12 | Grid 2D + movimiento N/S/E/O | `Nivel3/16,17` | Grid + mover + llenado automático |
| 13 | Composición 3 niveles | `Nivel3/18,37` | Edificio→Pisos→Deptos |
| 14 *(ligero)* | Mock composición + repaso | repaso D8–13 | — |
| 15 | Ajedrez grid + hotel (overlap) | `Nivel3/38,39` | Pieza sabe su movimiento; validar overlap por rango |
| 16 | CSV simple + header N | `Nivel4/19,20` | `Scanner`+`split`+header |
| 17 | Lectura por tipo + bloques | `Nivel4/21,22` | Parse por tipo; bloques |
| 18 | Multi-archivo + opcionales | `Nivel4/23,40` | Join; campos opcionales (sentinel `-`) |
| 19 | Bloques anidados + join 3 | `Nivel4/41,42` | Header anidado; join transitivo |
| 20 | Menú CLI + validación | `Nivel5/24,26` | `while`+`switch`, validar entrada |
| 21 *(ligero)* | Mock archivos+menú + repaso | repaso D16–20 | — |
| 22 | Estadísticas/anomalías + submenú | `Nivel5/25,43` | Reporte; submenú (volver con 0) |
| 23 | CRUD con undo + parser comandos | `Nivel5/44,45` | Undo última op; REPL parse línea-a-línea |
| 24 | Examen completo P1 #1 (cronometrado) | `Nivel6/27` o `30` en frío | Resolver un examen entero bajo tiempo |
| 25 | **GATE P1** | 2 PDFs Prueba 1 pasada, en frío | **≥90% cronometrado**; si no → repetir débiles |

## Fase 2 — Interfaces + arquitectura (D26–30)

| Día | Foco | Archivos / material | Meta recall (en frío) |
|---|---|---|---|
| 26 | Interfaces + ISistema/Impl | `Nivel7/49,59` + `patrones-guia.md` (D8) | Contrato + impl, **programar contra interfaz** |
| 27 | Pila/Cola sobre arreglo | `Nivel7/60,61` | LIFO/FIFO con índices, wrap por módulo |
| 28 *(ligero)* | Repaso interfaces + flashcards | repaso D26–27 | — |
| 29 | Capas `dominio`/`logica` reales | `Nivel7` prompt #9 (split en paquetes) | `javac logica/*.java dominio/*.java` |
| 30 | Re-test diagnóstico + arrancar Singleton | `diagnostico.md` otra vez, `Nivel8/50` | Comparar % vs Día 1 (medir progreso) |

---

## D31–90 (resumen — detalle en `blueprint-90dias.md`)

- **D31–60 Fase 3 — Patrones:** Singleton (`Nivel8/50,54,64`) → Factory (`51,55,65`) → Strategy (`52,56,66`) → **Visitor** (`53,57,58,67`, más días). Cada patrón: construir en frío → Feynman (`patrones-guia.md`) → interleave con previos.
- **D61–75 Fase 4 — Integración:** `Nivel9/62,63,68` + `mock-prueba2.md` + PDFs Segunda Prueba. **GATE D75: 2 Prueba-2 ≥90%.**
- **D76–90 Fase 5 — Overlearn + taper:** interleaving de todo, mock cronometrado cada 2–3 días, cerrar error-log, Feynman capstone. Anclar a fecha real de examen.

> Marca cada día al cerrarlo. Si fallas un GATE, NO avances: repite la fase débil. La velocidad sale del dominio.
