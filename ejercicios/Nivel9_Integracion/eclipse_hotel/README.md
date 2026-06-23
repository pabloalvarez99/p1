# Hotel EIC — EXAMEN REAL 2023 resuelto (Singleton + Factory)

Solución de referencia del **Problema 2 de la Prueba 2 del 09-dic-2023**. El segundo combo real, **distinto a Jurassic**: aquí NO hay Visitor, hay **Singleton + Factory + archivo por bloques + lógica de asignación**.

- **Singleton**: el `SistemaHotel` es instancia única (lo pide el enunciado).
- **Factory**: `HabitacionFactory` (S / C,cap) y `PasajeroFactory` (PREMIUM / NORMAL).
- **Polimorfismo "sabe-si-puede"**: cada `Pasajero` decide si puede alojarse (PREMIUM solo en habitación vacía; NORMAL si hay espacio). Sin `instanceof`.
- **I/O solo en App**; Sistema calcula y expone.
- **Sin ciclos anidados**: la búsqueda de habitación se extrae a un método.

## Reglas (del enunciado)

- PREMIUM: cualquier habitación, pero **sin compartir** (debe estar vacía; al entrar la deja exclusiva).
- NORMAL: cualquier habitación con espacio.
- Sin cupo → **lista de espera**.
- Ganancia = `precio por persona × personas realmente alojadas`.

## Archivo `config.txt` (por bloques)

```
N                      (cantidad de habitaciones)
S | C,cap   × N        (S = simple cap 1; C,cap = compartida)
CAT:nombre,CAT:nombre  (pasajeros en orden de llegada)
precio                 (por persona)
```

## Estructura

```
eclipse_hotel/
  logica/    App (main, TODA la I/O)
  dominio/   SistemaHotel (Singleton) · Habitacion + Simple/Compartida · HabitacionFactory ·
             Pasajero + Premium/Normal · PasajeroFactory
  config.txt (raíz del proyecto)
```

## Salida esperada (idéntica al PDF del examen)

```
Habitación Compartida (4):
      PREMIUM ximena
Habitación Simple
      NORMAL pedro
Habitación Simple
      NORMAL juan
Habitación Compartida (3):
      NORMAL paula
      NORMAL diego
Habitación Compartida (1):
      PREMIUM katy
Lista de espera:
      PREMIUM klaus
Ganancia: 120000
```

> Nota: en la consola de Windows los acentos pueden verse como `Habitaci�n`. En Eclipse (UTF-8) se ven bien. La lógica y los montos son lo evaluado.

## Recrear en Eclipse

1. New Java Project (JRE 17). 2. Packages `logica` y `dominio`. 3. Pega las clases. 4. `config.txt` en la raíz. 5. `App` ▸ Run As ▸ Java Application.

## Terminal (opcional)

```bash
cd eclipse_hotel
javac logica/*.java dominio/*.java
java logica.App
```

> Junto a `eclipse_jurassic` (Visitor) tienes los DOS patrones-combo que más caen: Visitor puro y Singleton+Factory. Recréalos de memoria. Análisis: `../../../aprendizaje/examen-real-analisis.md`.
