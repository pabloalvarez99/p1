# Nivel 0 — OOP básico (ejemplos RESUELTOS para estudiar)

Para arrancar desde cero (Días 1–2 del `calendario.md`). Aquí los conceptos están **resueltos** — estúdialos, predice su salida, modifícalos. Luego practica EN FRÍO con los enunciados de `Nivel1`.

> Worked-example effect: el novato aprende más rápido estudiando ejemplos completos ANTES de resolver. Después, active recall con `Nivel1+`.

| Archivo | Concepto |
|---|---|
| `Demo1_ClaseObjeto.java` | clase, atributo `private`, constructor, método, `toString`, crear objetos |
| `Demo2_Encapsulacion.java` | `private` + getters + validación (depositar/retirar) |
| `Demo3_StaticArreglo.java` | atributo `static` (compartido) + arreglo fijo de objetos |
| `Demo4_Herencia.java` | `abstract` + `extends` + `override` (método plantilla) |
| `Demo5_Polimorfismo.java` | arreglo heterogéneo + recorrido polimórfico ("cada uno sabe su área") |

## Cómo usar (cada día)

1. Lee el código y **predice la salida** (generation effect).
2. Compila y corre. Compara con tu predicción y con el header.
3. Cierra el archivo y **reescríbelo en frío**. Compila. Compara.
4. Modifícalo (agrega un tipo, un método) → vuelve a correr.

## Compilar / correr

```bash
cd ejercicios/Nivel0_OOP_Basico
javac Demo1_ClaseObjeto.java && java Demo1_ClaseObjeto
# o todo el nivel:
javac *.java
```
