# Ejercicios POO - Plan progresivo

Estructura por niveles, dificultad creciente. Cada `.java` tiene enunciado, instrucciones, salida esperada y `// TODO` donde completar.

## Orden recomendado

| Nivel | Carpeta | Foco | Tiempo |
|---|---|---|---|
| 1 | `Nivel1_Fundamentos` | Clase, atributos, métodos, static, arreglos fijos, matrices, búsqueda binaria, frecuencias | 11 ejs × 30-45min |
| 2 | `Nivel2_Herencia` | abstract, override, polimorfismo, "sabe si puede", reportes por tipo | 8 ejs × 45min |
| 3 | `Nivel3_Composicion` | Objeto dentro de objeto, grid 2D, movimiento, composición de 3 niveles, ajedrez, hotel-reservas | 8 ejs × 1h |
| 4 | `Nivel4_Lectura_Archivos` | Scanner, split CSV, header, bloques, multi-archivo, opcionales `-`, bloques anidados, join 3 archivos | 8 ejs × 45min |
| 5 | `Nivel5_Menus_CLI` | while+switch, validación, reportes, submenús anidados, undo, parser comandos | 6 ejs × 1h |
| 6 | `Nivel6_Examenes_Completos` | Sistemas tipo prueba real (Coleccionista, Mapaches, Gran Guerra, Cursos, Biblioteca, Zoo, Torneo) | 7 ejs × 3h |

### Nuevos ejercicios avanzados (31-48)

- **N1**: 31 Matriz 2D, 32 Insertar ordenado + Búsqueda binaria, 33 Histograma + Top K
- **N2**: 34 Trabajador abstracto + reporte por tipo, 35 Vehículos heterogéneos top-N, 36 Pago abstracto + Boleta
- **N3**: 37 Edificio→Pisos→Deptos, 38 Ajedrez 8x8, 39 Hotel reservas con rangos
- **N4**: 40 CSV con opcionales `-`, 41 Bloques anidados (cat→items), 42 Join 3 archivos (autores↔libros↔préstamos)
- **N5**: 43 Menú con submenú, 44 CRUD con undo última op, 45 Parser comandos REPL
- **N6**: 46 Biblioteca (multas), 47 Zoológico (dietas, compatibilidad), 48 Torneo (tabla posiciones)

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
