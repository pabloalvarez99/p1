# Día de la prueba — plan de las 3 horas

> Lunes. 3 horas. 60% = 4.0. Esto es CÓMO gastar el tiempo, en qué orden, sin entrar en pánico. Imprime/repasa esto + `chuleta-mental.md` antes de entrar.

## Antes de tocar el teclado (0–10 min)

1. **Lee la prueba COMPLETA dos veces** (lo exige el enunciado y te salva de malinterpretar).
2. Marca con lápiz: ¿hay **ruteo**? ¿qué patrón pide el sistema (Visitor/Singleton/Factory)? ¿qué consultas? ¿formato del archivo (coma o `;`)? ¿qué entregas en papel?
3. Crea el proyecto Eclipse: New Java Project (JRE 17), packages `logica` y `dominio`, pon el `.txt` de ejemplo en la raíz.

## Orden recomendado (gana puntos rápido primero)

### 1) Ruteo, si lo hay (~30%) → 25–35 min
- Puntos rápidos, sin programar. Sigue `ruteo-guia.md`: traza `main` línea a línea, resuelve Singleton/Factory, dibuja la GUI según el layout.
- Responde TODO lo que pide (dibujo + qué botón + qué hace la X). No lo dejes para el final.

### 2) Diagrama de clases EN PAPEL (~15–20%) → 20 min
- Hazlo ANTES de codear: te ordena la cabeza y es plata asegurada. Sigue `diagrama-clases-guia.md`.
- Cajas con visibilidad (`-` privado, `+` solo lo necesario), herencia ▷ sólida, implements ▷ punteada, el Sistema ◆ contiene la lista, dependencias del Visitor.
- Entrégalo con tu nombre (hojas sin nombre no se revisan).

### 3) El sistema (código) → ~90 min
Orden de tipeo (de `plantilla-prueba2.md`), usando `Alt+Shift+S` para constructor/getters:
1. `logica/ISistema` (las operaciones que pide).
2. `logica/VisitorX` (si Visitor) / interfaces.
3. `dominio/X` abstracta + subtipos (con `aceptar` si Visitor).
4. `dominio/XFactory`.
5. `dominio/*Visitor` / lógica.
6. `dominio/SistemaImpl` (o Singleton si lo piden).
7. `logica/App` — **TODA la I/O acá** (Scanner + println).
- Compila seguido (`Ctrl+Shift+B`). Corre con el `.txt` de ejemplo. Compara con la salida del enunciado.

### 4) Cierre → 15 min
- Verifica salida vs ejemplo. Redondea montos (`Math.round`).
- **Exporta .zip**: File ▸ Export ▸ Archive File ▸ sube a Campus Virtual.
- Entrega las hojas (diagrama/modelo) CON NOMBRE.

## Árbol de decisión de patrón (qué te están pidiendo)

- "aplicar una operación / calcular algo distinto por tipo, sin tocar las clases" → **Visitor** (casi siempre).
- "una sola instancia / el Sistema es único" → **Singleton** (ctor privado + `getInstance`).
- "crear distintos tipos desde el archivo" → **Factory** (`switch` + `default throw`).
- "distintas formas de calcular lo mismo / intercambiable" → **Strategy** (raro en examen).
- Casi siempre: **herencia** + clase **Sistema** + I/O en **App**.

## Reglas que cuestan puntos (chequea al final)

- [ ] CSV: usa el separador del enunciado (**coma** en exámenes recientes).
- [ ] `List` está OK en P2 (no te obligues a arreglo fijo).
- [ ] **I/O solo en App** (dominio no imprime).
- [ ] **Sin `instanceof`** (Visitor / polimorfismo).
- [ ] **Sin ciclos anidados** (extrae métodos: `buscar`, `aplicar`).
- [ ] Visibilidad correcta, **sin gets/sets de más**.
- [ ] Montos **redondeados a la unidad**.
- [ ] Diagrama/modelo en papel CON NOMBRE.
- [ ] Proyecto exportado .zip a Campus Virtual.

## Si te trabas (protocolo anti-pánico)

1. Vuelve al **esqueleto memorizado** (`Ejercicio72` / `plantilla-prueba2`). Escríbelo aunque no tengas la lógica fina.
2. Empieza por la **interface ISistema** copiando las operaciones del enunciado. El resto cuelga de ahí.
3. Haz que **compile y corra con lo básico** (leer archivo + listar) → ya tienes puntos. Luego agrega cada consulta.
4. Una consulta a la vez: escribe un Visitor, córrelo, sigue. No intentes todo de una.
5. Respira. Tienes los 2 moldes en la cabeza (Visitor = jurassic, Singleton+Factory = hotel). El enunciado solo cambia el dominio.

## Reparto de tiempo (resumen)

| Bloque | Min |
|---|---|
| Leer 2× + setup | 10 |
| Ruteo (si hay) | 30 |
| Diagrama en papel | 20 |
| Código sistema | 90 |
| Verificar + .zip + entrega | 15 |
| Buffer | 15 |

> Si NO hay ruteo, ese tiempo va al sistema (más consultas, mejor verificación). Lee el enunciado y reparte.
