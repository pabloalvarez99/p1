# Nivel 7 — Interfaces + Arquitectura por capas

Puente entre Prueba 1 (fundamentos) y Prueba 2 (patrones). El curso EXIGE este estilo:

- Capas: `logica/` (interfaces + `App` + `ISistema`) y `dominio/` (clases concretas).
- Contratos con interfaz: `ISistema`, `ICuentaBancaria`, etc. + clase `*Impl`.
- **Programar contra la interfaz**: `ISistema s = new SistemaImpl();`.

> En el banco los ejercicios son **un archivo** (clase pública = nombre archivo) para compilar/correr rápido.
> El comentario de cabecera de cada `.java` muestra cómo se separaría en paquetes `dominio`/`logica` en la prueba real.

## Resuelto (referencia)

- `Ejercicio49_ISistema_Impl.java` — interfaz `ISistema` + `SistemaImpl`, programar-contra-interfaz, validación de duplicado con método extraído.
- `Ejercicio59_IRepositorio_Impl.java` — `IRepositorio` + impl, swap-remove, sin duplicados, búsqueda extraída.
- `Ejercicio60_IPila_Array.java` — `IPila` + `PilaArray` (LIFO, pop/peek seguros en vacía).
- `Ejercicio61_ICola_Circular.java` — `ICola` + `ColaCircular` (FIFO con wrap por módulo).

## Enunciados para construir tú (active recall)

Cada uno: atributos `private`, arreglos fijos, `toString`, validación al insertar, **sin loops anidados** (extraer `existe`/`buscar`).

1. **IRepositorio** `<agregar, eliminar, total, contiene>` + `RepositorioImpl` sobre arreglo fijo.
2. **IPila** (push/pop/peek/vacia) + `PilaArray` (LIFO, tope con índice).
3. **ICola** (encolar/desencolar) + `ColaArray` circular sobre arreglo fijo.
4. **IAgenda** (agregar contacto, buscar por nombre) + impl; rechazar duplicados.
5. **Programar-contra-interfaz**: una `ISistema` con DOS impls intercambiables (`SistemaImpl`, `SistemaImplOrdenado`) y `main` que usa solo la interfaz.
6. **Capacidad y capa**: `ICatalogo` con tope; lanzar `IllegalStateException` al exceder.
7. **Interfaz con default method**: `IDescribible { String etiqueta(); default String banner(){...} }`.
8. **Múltiples interfaces**: clase `Robot implements IMovible, IDescribible`.
9. **Separación real**: reescribe el #1 en DOS archivos + paquetes `logica`/`dominio` y compila con `javac logica/*.java dominio/*.java`.
10. **ISistema bancario** (preludio a patrones): `agregarCuenta`, `saldoTotal`, `reporte` — sin patrones aún.

## Compilar / correr

```bash
cd ejercicios/Nivel7_Interfaces_Arquitectura
javac Ejercicio49_ISistema_Impl.java
java Ejercicio49_ISistema_Impl
```
