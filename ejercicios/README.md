# Ejercicios POO - Plan progresivo

Estructura por niveles, dificultad creciente. Cada `.java` tiene enunciado, instrucciones, salida esperada y `// TODO` donde completar.

## Orden recomendado

| Nivel | Carpeta | Foco | Tiempo |
|---|---|---|---|
| 0 | `Nivel0_OOP_Basico` | Ejemplos RESUELTOS de arranque: clase, encapsulación, static, herencia, polimorfismo | 5 demos |
| 1 | `Nivel1_Fundamentos` | Clase, atributos, métodos, static, arreglos fijos, matrices, búsqueda binaria, frecuencias | 11 ejs × 30-45min |
| 2 | `Nivel2_Herencia` | abstract, override, polimorfismo, "sabe si puede", reportes por tipo | 8 ejs × 45min |
| 3 | `Nivel3_Composicion` | Objeto dentro de objeto, grid 2D, movimiento, composición de 3 niveles, ajedrez, hotel-reservas | 8 ejs × 1h |
| 4 | `Nivel4_Lectura_Archivos` | Scanner, split CSV, header, bloques, multi-archivo, opcionales `-`, bloques anidados, join 3 archivos | 8 ejs × 45min |
| 5 | `Nivel5_Menus_CLI` | while+switch, validación, reportes, submenús anidados, undo, parser comandos | 6 ejs × 1h |
| 6 | `Nivel6_Examenes_Completos` | Sistemas tipo prueba real (Coleccionista, Mapaches, Gran Guerra, Cursos, Biblioteca, Zoo, Torneo) | 7 ejs × 3h |
| 7 | `Nivel7_Interfaces_Arquitectura` | interfaces, `ISistema`/`Impl`, programar-contra-interfaz, repo/pila/cola sobre arreglo fijo | 4 resueltos + enunciados |
| 8 | `Nivel8_Patrones` | **Singleton · Factory · Strategy · Visitor** en varios dominios | 16 resueltos + enunciados |
| 9 | `Nivel9_Integracion` | **Prueba 2 real:** patrones combinados + lectura de archivo por capas | 16 sistemas resueltos |

### Nuevos ejercicios avanzados (31-48)

- **N1**: 31 Matriz 2D, 32 Insertar ordenado + Búsqueda binaria, 33 Histograma + Top K
- **N2**: 34 Trabajador abstracto + reporte por tipo, 35 Vehículos heterogéneos top-N, 36 Pago abstracto + Boleta
- **N3**: 37 Edificio→Pisos→Deptos, 38 Ajedrez 8x8, 39 Hotel reservas con rangos
- **N4**: 40 CSV con opcionales `-`, 41 Bloques anidados (cat→items), 42 Join 3 archivos (autores↔libros↔préstamos)
- **N5**: 43 Menú con submenú, 44 CRUD con undo última op, 45 Parser comandos REPL
- **N6**: 46 Biblioteca (multas), 47 Zoológico (dietas, compatibilidad), 48 Torneo (tabla posiciones)

### Prueba 2 — Interfaces + Patrones (49-84)

- **N0** (resueltos): Demo1-5 OOP básico para arrancar de cero.
- **N7** (49,59-61): `ISistema`/`Impl`, `IRepositorio`, `IPila`, `ICola`.
- **N8** (50-58,64-71): Singleton, Factory, Strategy, Visitor — 16 resueltos en dominios variados (incl. Visitor sobre árbol de expresión).
- **N9** (62,63,68,72-84): 16 sistemas tipo Prueba 2 que **combinan patrones + lectura de archivo por capas**, cubriendo los 12 twists (no-participa, ranking, overlap, join, singleton-sistema, menú, sentinel, escribir-archivo…).
- **Estudio + mocks:** ver `../aprendizaje/` (blueprint, cram, plantilla, chuleta, teoría, `mocks/` con 9 exámenes + `mocks/soluciones/` resueltas).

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
