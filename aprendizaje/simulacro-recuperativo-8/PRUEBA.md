# Examen Recuperativo (SIMULACRO 8) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Simulacro 8, wrinkle nuevo: **promedio vía Visitor** (suma + conteo, no solo total). EN FRÍO. Datos: `animales.txt`, `producciones.txt`. Solución: `../../ejercicios/Nivel9_Integracion/eclipse_granja/`.

## Instrucciones

1. Lea DOS veces. Herencia. **Visitor** para los cálculos. **Factory**. **Sistema** + toda la **I/O en la App**. Sin ciclos anidados. **javadoc**. Diagrama en papel (20%). Export .zip.

---

## Problema. Granja Productiva (1000 puntos)

Una granja gestiona **animales** que producen. Tipos: **Vaca** (leche), **Gallina** (huevos), **Oveja** (lana).

Todos: `codigo`, `rut_dueño`, `nombre_dueño`. Extra: Vaca → raza (texto); Gallina → edad (int); Oveja → finura (int).

**Valor** de la producción = `unidades_producidas · valor_unidad`, con `valor_unidad`: Vaca 500, Gallina 200, Oveja 1000.

Archivos (CSV coma): `animales.txt` (`codigo,rut,nombre,tipo,extra`) y `producciones.txt` (`codigo,unidades`; si el código se repite, **acumular**).

## Requerimientos

1. Vía **Visitor**: el **valor total**, el **valor solo de vacas**, y el **promedio de unidades producidas por animal** (total unidades ÷ número de animales).
2. Liste cada animal: `TIPO: codigo nombre unidades valor`.
3. `SistemaFactory.getSistema(tipo)` (0 = normal, 1 = certificado). El **certificado** solo cuenta la producción de animales con **≥ 5 unidades**; el resto cuenta 0 (pero igual aparecen y entran al promedio). Responda (1) y (2) con ambos.

## Consideraciones

- **Un dueño = un animal**: si el `rut` ya existe, **omitir**.
- El promedio se calcula sobre **todos** los animales registrados (incluso los que quedaron en 0).
- `List`. CSV coma. I/O solo en App.

## Ejemplo de ejecución (con los `.txt` de esta carpeta)

```
NORMAL
-----------------------------
ValorTotal: 25000
ValorVacas: 7000
PromedioUnidades: 18.0
ListaAnimales:
VACA: AN1 ANA 10 u valor 5000
GALLINA: AN2 BETO 50 u valor 10000
OVEJA: AN3 CATA 8 u valor 8000
VACA: AN4 DANI 4 u valor 2000

CERTIFICADO
-----------------------------
ValorTotal: 23000
ValorVacas: 5000
PromedioUnidades: 17.0
ListaAnimales:
VACA: AN1 ANA 10 u valor 5000
GALLINA: AN2 BETO 50 u valor 10000
OVEJA: AN3 CATA 8 u valor 8000
VACA: AN4 DANI 0 u valor 0
```
ANX (rut 111) se omite. AN2 acumula 30+20=50. NORMAL promedio = (10+50+8+4)/4 = 18.0. CERTIFICADO: AN4 con 4<5 → 0, promedio (10+50+8+0)/4 = 17.0.

## Lo nuevo (wrinkle)

- **Promedio** en el Visitor: acumular **suma + conteo** y devolver `suma/conteo`. (Distinto de solo totalizar.)

## Entregables

- [ ] Diagrama de clases (20%).
- [ ] Código (80%).
- [ ] .zip a Campus Virtual.

> Compara con `eclipse_granja/`.
