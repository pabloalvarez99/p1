# Error-log — causa raíz, no síntoma

> Disciplina del blueprint (bloque E): cada bug → una línea aquí + una flashcard.
> La regla: anota el **error exacto** (en backticks) y la **causa raíz**, no el parche.
> Repasa esta tabla los domingos: patrones recurrentes = tu próxima sesión de drills.

## Reglas

1. Error exacto del compilador/runtime, copiado literal, entre backticks.
2. Causa raíz = *por qué* pasó, no *qué* tocaste.
3. Si el mismo error aparece 2+ veces → crea flashcard en `flashcards.md` y haz un drill dedicado.
4. Nunca "ajustar el `println` para que calce". Entender.

## Tabla

| Fecha | Tema | Error exacto | Causa raíz | Fix | ¿Tarjeta? |
|---|---|---|---|---|---|
| 2026-06-19 | (ejemplo) Visitor | `cannot find symbol: method visitar(Cuenta)` | `aceptar` recibía `Cuenta` (estático) en vez de `this` (concreto) → no resolvía el overload | cada concreta hace `v.visitar(this)` | sí (D5) |
| | | | | | |

## Errores clásicos del curso (pre-cargados — anticípalos)

- `cannot find symbol` al compilar un solo archivo → faltó compilar dependencias; usa `javac *.java` del nivel.
- `NoSuchElementException` en `Scanner.nextLine()` → se acabó stdin (prueba con pipe mal armada); no es tu bug.
- Consola Windows muestra `Montaña` como `Monta?a` → encoding de stdout; `equals` interno funciona si ambos lados leen el mismo encoding.
- `%f` de `printf` imprime coma decimal según locale → usa redondeo + concatenación (`Math.round(x*100)/100.0`).
- Olvidar `default -> throw` en un Factory `switch` → no compila (switch expr exige exhaustividad o default).
