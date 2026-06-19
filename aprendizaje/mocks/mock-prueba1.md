# Mock Prueba 1 — Refugio de Animales

> Tiempo: **90 min**, libro cerrado. Resuelve EN FRÍO, compila, corre, compara contra "Salida esperada". Autocorrige con la rúbrica. Cada fallo → `error-log.md`.
> Temas P1: herencia/`abstract`, polimorfismo (sabe-si-puede), composición, lectura de archivo, menú CLI, validaciones. **Sin patrones.**

## Enunciado

Un refugio gestiona animales heterogéneos. Implementa:

- `abstract Animal` con `nombre`, `edad` (private), `toString()`, y método abstracto `sonido()` y `costoMensual()`.
- `Perro` (costoMensual = 15000), `Gato` (costoMensual = 10000), `Conejo` (costoMensual = 7000). Cada uno define su `sonido()`.
- `Refugio` (composición): arreglo fijo de `Animal` (máx 50). Métodos: `agregar(Animal)` (rechaza si lleno), `costoTotal()`, `contarPorTipo(String)`, `listar()`.
- Lectura: `data/animales.txt`, formato `tipo;nombre;edad` por línea.
- Menú CLI (`while`+`switch`):
  1. Listar animales
  2. Costo mensual total
  3. Contar por tipo
  4. Agregar animal (pedir tipo;nombre;edad)
  0. Salir

## Formato `data/animales.txt`

```
perro;Toby;3
gato;Michi;2
conejo;Bunny;1
perro;Rex;5
```

## Reglas (las evalúa la pauta)

- Atributos `private`, arreglos fijos, `toString()` en `Animal`.
- **Sin loops anidados**: `contarPorTipo` y búsquedas → método extraído.
- `costoMensual()` polimórfico (cada subclase sabe el suyo). **Nada de `instanceof`.**
- Validar capacidad al agregar.

## Salida esperada (entrada: 1, 2, 3, perro, 0)

> El menú se reimprime cada vuelta (así sale con `stdin` por pipe). Solución de referencia: `soluciones/refugio/`.

```
--- Refugio ---
1. Listar
2. Costo total
3. Contar por tipo
4. Agregar
0. Salir
Perro Toby (3) - Guau
Gato Michi (2) - Miau
Conejo Bunny (1) - Toc
Perro Rex (5) - Guau
--- Refugio ---
1. Listar
2. Costo total
3. Contar por tipo
4. Agregar
0. Salir
Costo mensual total: $47000
--- Refugio ---
1. Listar
2. Costo total
3. Contar por tipo
4. Agregar
0. Salir
Cantidad: 2
--- Refugio ---
1. Listar
2. Costo total
3. Contar por tipo
4. Agregar
0. Salir
Chao
```

(Costo: 15000+10000+7000+15000 = 47000)

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Animal` abstracta + 3 subclases con `sonido`/`costoMensual` polimórficos | 25 |
| `Refugio` con arreglo fijo + `agregar` validado + `costoTotal` | 20 |
| Lectura de archivo correcta (split, parse edad) | 15 |
| Menú CLI funcional (while+switch, opción 0 sale) | 20 |
| `contarPorTipo` sin loop anidado (método extraído) | 10 |
| `toString`, sin `instanceof`, atributos `private` | 10 |

**≥90 = nivel top 1%.** <70 → repasa Nivel1–5 y reintenta en 7 días.
