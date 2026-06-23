# Examen Recuperativo (SIMULACRO) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Paralelo | ( ) APaolini ( ) MMoraga ( ) ERoss |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Simulacro con el formato real del recuperativo. Siéntalo EN FRÍO, 3 h, sin mirar soluciones. Entrega: diagrama de clases en papel (20%) + código (80%). Datos: `materiales.txt`, `entregas.txt` (en esta carpeta). Solución de referencia (NO mirar hasta terminar): `../../ejercicios/Nivel9_Integracion/eclipse_reciclaje/`.

## Instrucciones

1. Lea la prueba completa DOS veces antes de empezar.
2. Use orientación a objetos. DEBE usar **herencia**.
3. DEBE utilizar el patrón **Visitor** para responder las preguntas de cálculo (1 y 2).
4. Implemente el patrón **Factory** para crear los tipos de material.
5. Use la arquitectura vista en clase: DEBE crear un **Sistema**. Toda la **lectura de datos y salidas a pantalla se hacen desde la App**.
6. **No** se permiten ciclos dentro de ciclos. Use funciones.
7. Las operaciones del Sistema deben documentarse con **javadoc**.
8. El código debe pensar en el futuro: fácil agregar un nuevo tipo de material.
9. Exporte el proyecto como **.zip** (Export ▸ Archive File) a Campus Virtual. Diagrama en papel CON NOMBRE.

---

## Problema. Centro de Reciclaje (1000 puntos)

Un centro de reciclaje recibe **materiales** de distintos proveedores y debe calcular cuánto paga por ellos. Hay 3 tipos de material: **Papel**, **Vidrio**, **Plástico**.

Todos los materiales tienen: `codigo`, `rut_proveedor`, `nombre_proveedor`. Además, cada tipo tiene una característica extra:

| Tipo | Extra |
|---|---|
| Papel | gramaje (entero) |
| Vidrio | color (texto: "transparente", "verde", ...) |
| Plástico | tipo PET (entero, 1 a 7) |

El **pago** a cada material se calcula así:
- **Papel:** `200 · kilos`
- **Vidrio:** si el color es "transparente" → `400 · kilos`; si no → `250 · kilos`
- **Plástico:** `1000 · tipoPET` (NO depende de los kilos)

Los materiales están en `materiales.txt` (una línea por material):
```
codigo,rut_proveedor,nombre_proveedor,tipo,extra
```

Los kilos entregados están en `entregas.txt`:
```
codigo,kilos
```
Si un `codigo` aparece más de una vez, los kilos se **acumulan**.

## Requerimientos

Construya una aplicación Java que lea ambos archivos y realice:

1. Calcule y escriba el total de dinero pagado en:
   a. Papel con gramaje **mayor a 90**.
   b. Vidrio **transparente**.
   c. Total considerando todos los materiales.
2. Escriba el/los `codigo` con **más caracteres** (si hay empate, muéstrelos todos).
3. Liste todos los materiales: `TIPO: codigo rut nombre kilos`.
4. Construya una versión alternativa del Sistema vía `SistemaFactory.getSistema(tipo)` (0 = normal, 1 = estricto). El **estricto** NO contabiliza (0 kilos) los materiales con **menos de 5 kilos** entregados; igual aparecen en la lista. Responda (1), (2) y (3) con ambos sistemas.

## Consideraciones

- Un proveedor tiene un solo material. Si un `rut` ya tiene material y se lee otro a su nombre, **omítalo**.
- `List` permitido. CSV con **coma**. Redondeo no requerido (montos ya enteros).
- Diagrama de clases (20%) en papel; código (80%).

## Ejemplo de ejecución (con los `.txt` de esta carpeta)

```
NORMAL
-----------------------------
TotalPapelGramajeAlto: 2000.0
TotalVidrioTransparente: 3600.0
TotalGeneral: 6600.0
CodigosMasLargos: MAT300 MAT400
ListaMateriales:
PAPEL: MAT1 111 ANA 10 kg
VIDRIO: MAT2 222 BETO 5 kg
PLASTICO: MAT300 333 CATA 7 kg
VIDRIO: MAT400 444 DANI 4 kg

ESTRICTO
-----------------------------
TotalPapelGramajeAlto: 2000.0
TotalVidrioTransparente: 2000.0
TotalGeneral: 5000.0
CodigosMasLargos: MAT300 MAT400
ListaMateriales:
PAPEL: MAT1 111 ANA 10 kg
VIDRIO: MAT2 222 BETO 5 kg
PLASTICO: MAT300 333 CATA 7 kg
VIDRIO: MAT400 444 DANI 0 kg
```

## Entregables

- [ ] Diagrama de clases en papel (20%).
- [ ] Código Java (80%): herencia + Visitor + Factory + SistemaFactory + Sistema + App con toda la I/O.
- [ ] Proyecto exportado .zip a Campus Virtual.

> Al terminar, compara con `eclipse_reciclaje/`. Rúbrica orientativa: Visitor 25 · Factory+SistemaFactory 20 · join+acumular+unicidad 20 · I/O en App/List/coma/javadoc 15 · diagrama 20.
