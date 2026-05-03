# Ejercicios POO - Plan progresivo

Estructura por niveles, dificultad creciente. Cada `.java` tiene enunciado, instrucciones, salida esperada y `// TODO` donde completar.

## Orden recomendado

| Nivel | Carpeta | Foco | Tiempo |
|---|---|---|---|
| 1 | `Nivel1_Fundamentos` | Clase, atributos, métodos, static, arreglos fijos | 8 ejs × 30min |
| 2 | `Nivel2_Herencia` | abstract, override, polimorfismo, "sabe si puede" | 5 ejs × 45min |
| 3 | `Nivel3_Composicion` | Objeto dentro de objeto, grid 2D, movimiento N/S/E/O | 5 ejs × 1h |
| 4 | `Nivel4_Lectura_Archivos` | Scanner, split CSV, header, bloques, multi-archivo | 5 ejs × 45min |
| 5 | `Nivel5_Menus_CLI` | while+switch, validación, reportes/anomalías | 3 ejs × 1h |
| 6 | `Nivel6_Examenes_Completos` | Sistemas tipo prueba real | 4 ejs × 3h |

## Reglas globales (igual que pruebas reales)

- Atributos `private`. Getters solo donde necesario.
- Arreglos de tamaño fijo. NO `ArrayList` salvo si el ejercicio lo permite.
- **Sin loops anidados**. Si necesitas buscar dentro de loop → extrae método.
- Cada tipo polimórfico "sabe" sus reglas (no `instanceof` en padre).
- `toString()` en cada clase modelo.
- Validaciones al insertar (capacidad, duplicados, valor máx).

## Cómo trabajar

1. Lee enunciado 2 veces.
2. Diseña en papel (5 min) antes de tipear.
3. Implementa, compila, ejecuta.
4. Compara salida con la esperada.
5. Si algo falla, debuggea solo ANTES de revisar solución.

## Compilar y ejecutar

```bash
cd Nivel1_Fundamentos
javac Ejercicio01_Persona.java
java Ejercicio01_Persona
```
