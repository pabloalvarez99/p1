# Flashcards SRS — POO + Patrones

> Intervalos: **1 → 3 → 7 → 16 → 35 días**. Acierto avanza, fallo reinicia a 1.
> Columna `Próx` = fecha próximo repaso. `Int` = intervalo actual (días).
> Procedural = acierta SOLO si compila + salida correcta + bajo tiempo.
> Agrega 1 tarjeta por cada bug (bloque E). Sembrado abajo; expande tú.

## Cómo usar

1. Bloque R: repasa todas con `Próx <= hoy`.
2. Tapa la respuesta. Recupera en voz alta o en página en blanco.
3. Acierto → sube `Int` al siguiente (1→3→7→16→35), recalcula `Próx`.
4. Fallo → `Int=1`, `Próx=mañana`.

---

## Declarativas (qué / por qué)

| # | Pregunta | Respuesta | Int | Próx |
|---|---|---|---|---|
| D1 | ¿Qué resuelve **Singleton**? | Garantizar **una sola instancia** + punto de acceso global. Ctor privado + `static` instancia + `getInstance()`. | 1 | 2026-06-20 |
| D2 | ¿Qué resuelve **Factory**? | Centralizar la **creación por tipo** (string/enum) sin que el cliente haga `new` de la concreta. Devuelve la abstracción. | 1 | 2026-06-20 |
| D3 | ¿Qué resuelve **Strategy**? | **Algoritmos intercambiables** tras una interfaz; inyectar/seleccionar el comportamiento en runtime sin `if` gigantes. | 1 | 2026-06-20 |
| D4 | ¿Qué resuelve **Visitor**? | Agregar **operaciones nuevas** a una jerarquía estable **sin tocar las clases**, vía **double dispatch** (`aceptar`/`visitar`). | 1 | 2026-06-20 |
| D5 | ¿Qué es **double dispatch** en Visitor? | El método ejecutado depende de DOS tipos: el de la cuenta (`aceptar`) y el del visitor (`visitar(this)` resuelve el overload correcto). | 1 | 2026-06-20 |
| D6 | ¿Por qué Visitor evita `instanceof`? | Cada elemento llama `visitor.visitar(this)`; el tipo de `this` elige el overload. El padre nunca pregunta "¿de qué tipo eres?". | 1 | 2026-06-20 |
| D7 | Factory vs Strategy — diferencia | Factory **crea objetos**; Strategy **elige comportamiento**. Un `Selector` de strategies se parece a un factory de algoritmos. | 1 | 2026-06-20 |
| D8 | ¿Qué es "programar contra la interfaz"? | Declarar variables/parámetros del tipo **interfaz** (`ISistema s = new SistemaImpl()`), no de la impl → intercambiable. | 1 | 2026-06-20 |
| D9 | Capas `dominio` vs `logica` (estilo curso) | `logica` = contratos/interfaces + entrada (`App`, `ISistema`, `Visitor`). `dominio` = modelo + impl concretas (clases, `*Factory`, `*Visitor`). | 1 | 2026-06-20 |
| D10 | `abstract` vs `interface` | `abstract` = clase parcial con estado + métodos compartidos, herencia única. `interface` = contrato puro, múltiple. | 1 | 2026-06-20 |
| D11 | Polimorfismo "sabe-si-puede" | Cada subclase implementa su propia regla (método sobreescrito). El padre NO usa `instanceof`. | 1 | 2026-06-20 |
| D12 | ¿Por qué no loops anidados (regla curso)? | Búsqueda dentro de loop → **extraer método** (`existe(x)`, `buscar(x)`). Más legible y testeable. | 1 | 2026-06-20 |

## Procedurales (construir de cero, cronometrado)

| # | Tarea | Meta tiempo | Int | Próx |
|---|---|---|---|---|
| P1 | Singleton `Banco` con `getInstance`, registro en arreglo fijo, prueba `b1==b2`. | 6 min | 1 | 2026-06-20 |
| P2 | Factory de `Cuenta{Ahorro,Corriente,Empresarial}` desde String con `switch` expr + `default throw`. | 8 min | 1 | 2026-06-20 |
| P3 | Strategy `EstrategiaDescuento` (3 concretas) + `Selector.seleccionar(tipo)`. | 8 min | 1 | 2026-06-20 |
| P4 | Visitor sobre jerarquía Cuenta: `aceptar(v)` + 2 visitors (comisión, suma). Double dispatch. | 12 min | 1 | 2026-06-20 |
| P5 | `ISistema` + `SistemaImpl` con `agregar` (valida duplicado) + `reporte()`. | 8 min | 1 | 2026-06-20 |
| P6 | Jerarquía herencia `abstract` con `toString` + arreglo heterogéneo + recorrido polimórfico. | 8 min | 1 | 2026-06-20 |
| P7 | Lectura archivo CSV con header N + bloques, a objetos vía `split(";")`. | 10 min | 1 | 2026-06-20 |
