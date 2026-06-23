# Examen Recuperativo (SIMULACRO 9) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Simulacro 9, wrinkle nuevo: **reporte AGRUPADO por tipo con subtotales** (estilo Property Boss real). EN FRÍO. Datos: `medicamentos.txt`, `ventas.txt`. Solución: `../../ejercicios/Nivel9_Integracion/eclipse_farmacia/`.

## Instrucciones

1. Lea DOS veces. Herencia. **Visitor** para los cálculos. **Factory**. **Sistema** + toda la **I/O en la App**. Sin ciclos anidados. **javadoc**. Diagrama en papel (20%). Export .zip.

---

## Problema. Farmacia (1000 puntos)

Una farmacia vende **medicamentos** de 3 tipos: **Generico**, **Marca**, **Controlado**.

Todos: `codigo`, `nombre`, `precio`. Extra: Generico → bioequivalente (texto); Marca → laboratorio (texto); Controlado → nº receta (int).

**Ingreso** por medicamento = `precio · unidades_vendidas`. El **Controlado** aplica **recargo 50%** (`× 1.5`, truncado a entero).

Archivos (CSV coma): `medicamentos.txt` (`codigo,nombre,tipo,precio,extra`) y `ventas.txt` (`codigo,unidades`; si el código se repite, **acumular**).

## Requerimientos

1. Vía **Visitor**: el ingreso **agrupado por tipo** (subtotal de Genéricos, de Marca, de Controlados) y el **TOTAL**. (Acumula en un bucket por tipo.)
2. Detalle: liste cada medicamento `TIPO: codigo nombre unidades ingreso`.
3. `SistemaFactory.getSistema(tipo)` (0 = normal, 1 = mayorista). El **mayorista** solo contabiliza ventas de **≥ 5 unidades** (el resto cuenta 0). Responda (1) y (2) con ambos.

## Consideraciones

- **Código único**: si un `codigo` ya existe, **omitir** el nuevo.
- `List`. CSV coma. I/O solo en App.

## Ejemplo de ejecución (con los `.txt` de esta carpeta)

```
NORMAL
Ingresos por tipo
  Genericos: $19000
  Marca: $12000
  Controlados: $9000
  TOTAL: $40000
Detalle:
  GENERICO: M1 Paracetamol 10 u ingreso 5000
  MARCA: M2 Tapsin 8 u ingreso 12000
  CONTROLADO: M3 Clonazepam 2 u ingreso 9000
  GENERICO: M4 Ibuprofeno 20 u ingreso 14000

MAYORISTA
Ingresos por tipo
  Genericos: $19000
  Marca: $12000
  Controlados: $0
  TOTAL: $31000
Detalle:
  GENERICO: M1 Paracetamol 10 u ingreso 5000
  MARCA: M2 Tapsin 8 u ingreso 12000
  CONTROLADO: M3 Clonazepam 0 u ingreso 0
  GENERICO: M4 Ibuprofeno 20 u ingreso 14000
```
El 2º "M1" (dup) se omite. M2 acumula 5+3=8. Controlado M3: 3000×2×1.5=9000. Mayorista: M3 con 2<5 → 0.

## Lo nuevo (wrinkle)

- **Reporte agrupado por tipo** con subtotales: el Visitor mantiene un acumulador por cada tipo (bucket), igual que el Property Boss real ("ingresos por tipo de bien raíz").

## Entregables

- [ ] Diagrama de clases (20%).
- [ ] Código (80%).
- [ ] .zip a Campus Virtual.

> Compara con `eclipse_farmacia/`.
