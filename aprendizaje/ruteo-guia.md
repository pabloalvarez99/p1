# Guía de Ruteo (Problema 1, ≈30% de la nota)

> Te dan código y debes decir **qué imprime / qué pasa / dibujar la GUI**. En la Prueba 2 real (2024) el ruteo mezcla **Singleton + Factory + Swing**. No se programa: se TRAZA a mano. Vale casi un tercio — no lo regales.

## Cómo trazar (método)

1. **Empieza por `main`**, línea por línea. Lleva en papel el valor de cada variable.
2. En cada llamada a método, **salta a ese método**, ejecútalo mentalmente, vuelve con el resultado.
3. **Singleton**: `X.getInstance()` siempre devuelve la MISMA instancia. Busca `configurar`/`getInstance` para saber cuál subclase quedó.
4. **Factory**: mira qué subclase crea según el parámetro. De ahí salen los comportamientos.
5. **Swing**: traduce los `add` a posiciones según el layout (tabla abajo).
6. **ActionListener**: solo el/los botón(es) que lo tengan reaccionan al click.
7. **`setDefaultCloseOperation`**: define qué hace la "X".

## Swing — lo mínimo para rutear

| Layout | Cómo coloca los componentes |
|---|---|
| `BorderLayout` | 5 regiones: `NORTH` (arriba), `SOUTH` (abajo), `EAST` (derecha), `WEST` (izquierda), `CENTER` (relleno). UNA cosa por región. |
| `BoxLayout` (`PAGE_AXIS`/`Y_AXIS`) | Apila vertical (de arriba a abajo) en orden de `add`. |
| `BoxLayout` (`LINE_AXIS`/`X_AXIS`) | En fila horizontal, orden de `add`. |
| `FlowLayout` | En fila, de izq a der, salta de línea si no cabe. |
| `GridLayout(f,c)` | Rejilla f×c, llena por filas. |

- `setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE)` → la "X" **no hace nada**.
- `EXIT_ON_CLOSE` → cierra la app. `DISPOSE_ON_CLOSE` → cierra la ventana.

## Ejemplo RESUELTO — el ruteo real de la Prueba 2 (22-jun-2024)

Resumen del código: `Configurador.preguntar()` pide 4 dígitos del RUT (a,b,c,d), calcula
`t = a + 10b + 100c + 1000d`, `q = t % 2`, y llama `MiFactory.configurar(q)`.
`configurar`: si `q % 2 == 0` → `MiFactory1`, si no → `MiFactory2` (Singleton: queda una instancia global).
`createGUI()` crea un panel con la factory, le agrega 5 botones B1..B5, y al ÚLTIMO (B5) le pone
un `ActionListener` que imprime `"Hola, soy el botón"`. La ventana usa `DO_NOTHING_ON_CLOSE`.

**Trazas la paridad:** `t = a + 10b + 100c + 1000d`. Como `10b,100c,1000d` son pares, la paridad de `t`
= paridad de `a` (**primer dígito del RUT**). Entonces:
- **primer dígito PAR** → `q=0` → `MiFactory1` (usa `BorderLayout`).
- **primer dígito IMPAR** → `q=1` → `MiFactory2` (usa `BoxLayout` vertical).

**1) Dibujo de la GUI** (depende de tu RUT):

`MiFactory1` (BorderLayout) — agrega por `switch(contador)`: B1→NORTH, B2→SOUTH, B3→EAST, B4→WEST, B5→CENTER:
```
+---------------------------+
|            B1             |   (NORTH)
+------+-------------+------+
|  B4  |     B5      |  B3  |   (WEST, CENTER, EAST)
+------+-------------+------+
|            B2             |   (SOUTH)
+---------------------------+
```

`MiFactory2` (BoxLayout PAGE_AXIS) — apila vertical en orden:
```
+-----------+
|    B1     |
|    B2     |
|    B3     |
|    B4     |
|    B5     |
+-----------+
```

**2) ¿Qué botón muestra un mensaje?** Solo **B5** tiene `ActionListener` → al presionarlo imprime
`Hola, soy el botón`. (Los demás no hacen nada.)

**3) ¿Qué pasa al presionar la "X"?** Nada: `DO_NOTHING_ON_CLOSE` ignora el cierre; la ventana queda abierta.

## Trampas frecuentes de ruteo

- Confundir `q % 2` cuando `q` ya es `t % 2` → razona la paridad del número completo.
- En `BorderLayout`, si agregan 2 cosas a la misma región, solo se ve la última.
- El listener suele estar en UNA variable que quedó apuntando al ÚLTIMO objeto del loop.
- Singleton: si `getInstance()` se llama antes de `configurar()`, devuelve `null` → NullPointer. Revisa el orden.
- `static` vs instancia: un contador `static` es compartido; uno de instancia se reinicia por objeto.

## Practica

Toma cualquier sistema resuelto de `../ejercicios/Nivel8_Patrones` o `Nivel9`, tapa la salida esperada, y **trázalo a mano** antes de correr. Compara. Repite hasta que tu traza coincida siempre.
