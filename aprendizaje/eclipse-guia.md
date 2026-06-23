# Guía Eclipse — recrear una Prueba 2 de cero, rápido

Para tu flujo: ves este repo como referencia y reconstruyes en **Eclipse (Java/Oracle)** de cero. Esta guía = setup + disciplina de paquetes + atajos que ahorran minutos + gotchas. Moldes verificados: `ejercicios/Nivel9_Integracion/eclipse_banco` (2 patrones) y `eclipse_misiones` (3 patrones).

## 1. Setup del proyecto (1 min)

1. **File ▸ New ▸ Java Project**. Nombre corto. JRE **17+** (el `switch` expression lo exige; si tienes 11, cambia los `switch`→`if/else` o sube el JRE en project properties).
2. Sobre `src`: **New ▸ Package** → `logica`. Repite → `dominio`.
3. Pon el **`.txt` de datos en la RAÍZ del proyecto** (al nivel de `src`, NO dentro de `src`). `App` lo lee con `new Scanner(new File("datos.txt"))`.

## 2. Disciplina de paquetes (la del curso)

- `logica` = contratos + entrada: `ISistema`, `VisitorX`, `EstrategiaX`, `App` (main).
- `dominio` = implementaciones: `X` abstracta + subtipos, `XFactory`, `*Visitor`, estrategias, `SistemaImpl`.
- Se importan entre sí (normal). Eclipse agrega los `import` solo (ver atajos).
- 1 clase pública por archivo. Clase pública = nombre del archivo.

## 3. Orden para tipear (no te trabas)

1. `logica/ISistema` (copia las operaciones del enunciado).
2. `logica/VisitorX` + `logica/EstrategiaX` (si aplican).
3. `dominio/X` abstracta + subtipos (con `aceptar` si hay Visitor).
4. `dominio/XFactory`.
5. `dominio/*Visitor`, estrategias + `Selector`.
6. `dominio/SistemaImpl`.
7. `logica/App` (main + `cargar`).
8. Run ▸ comparar con "salida esperada".

## 4. Atajos Eclipse que multiplican (úsalos)

| Atajo | Hace | Por qué importa |
|---|---|---|
| `Ctrl+Space` | autocompletar | velocidad + menos typos |
| `Ctrl+Shift+O` | organizar imports (agrega los que faltan) | resuelve `cannot resolve` de un golpe |
| `Ctrl+Shift+F` | formatear código | orden = menos errores tontos |
| `Ctrl+1` | quick fix (sobre el error rojo) | crea método/cast/import que falta |
| `Alt+Shift+S` ▸ **Generate Constructor using Fields** | constructor con todos los campos | no escribir `this.x=x` a mano |
| `Alt+Shift+S` ▸ **Generate Getters and Setters** | getters/setters | rápido y sin typos |
| `Alt+Shift+S` ▸ **Generate toString()** | `toString` base | luego lo ajustas al formato pedido |
| `Ctrl+Shift+T` | abrir clase por nombre | navegar |
| `Ctrl+Shift+R` | abrir archivo por nombre | navegar |
| `Syso` + `Ctrl+Space` | expande a `System.out.println()` | el más usado |

> Truco: declara los campos `private`, luego `Alt+Shift+S` genera constructor + getters. Escribes solo la lógica (Factory, Visitor, reglas). El boilerplate lo genera Eclipse.

## 5. Gotchas Eclipse (los que cuestan tiempo en prueba)

- **`FileNotFoundException`** → el `.txt` quedó dentro de `src` o mal nombrado. Va en la RAÍZ del proyecto. Refresca (`F5`) tras crearlo fuera de Eclipse.
- **`cannot be resolved to a type`** entre paquetes → falta el `import`. `Ctrl+Shift+O`.
- **`switch` da error de sintaxis** → JRE < 14. Project ▸ Properties ▸ Java Compiler ▸ sube a 17, o reescribe con `if/else`.
- **Acentos en consola Windows** (`Montaña`→`Monta?a`) → es solo display; `equals` interno funciona si lees del mismo archivo. No lo "arregles" tocando strings.
- **`NoSuchElementException`** en `Scanner.nextLine()` con menú → se acabó stdin. Guarda con `while (sc.hasNextLine())`.
- **Decimales con coma** (`1.050,0`) por `printf("%f")` y locale → usa concatenación (`"$" + x`) o redondeo `Math.round(x*100)/100.0`.
- **Run apunta a la clase equivocada** → click derecho sobre `App.java` ▸ Run As ▸ Java Application (no sobre una clase sin `main`).

## 6. Práctica que aprueba

Cierra los moldes. Proyecto Eclipse nuevo → reconstruye `eclipse_banco` (2 patrones) o `eclipse_misiones` (3 patrones) **de memoria**, siguiendo `plantilla-prueba2.md`. Corre, compara con la "salida esperada" del README del molde. Repite hasta que salga en <20 min sin mirar. Eso es nivel de prueba.

> Atajos memorizados + esqueleto memorizado = escribes una Prueba 2 entera mientras otros piensan dónde va el `aceptar`.
