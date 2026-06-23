# Examen Recuperativo (SIMULACRO 5) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Simulacro 5, el más exigente en arquitectura: **TRES variantes de Sistema** (el examen real tenía 2) + sobrepaso condicional. Siéntalo EN FRÍO. Datos: `clientes.txt`, `consumos.txt`. Solución (NO mirar hasta terminar): `../../ejercicios/Nivel9_Integracion/eclipse_telecom/`.

## Instrucciones

1. Lea DOS veces. Herencia. **Visitor** para la facturación. **Factory** para los tipos. **Sistema** + toda la **I/O en la App**. Sin ciclos anidados. **javadoc** en operaciones del Sistema. Diagrama en papel (20%). Export .zip.

---

## Problema. Compañía de Telecomunicaciones (1000 puntos)

Una compañía gestiona **planes** de clientes. Tipos: **Movil**, **Fibra**, **Prepago**.

Todos tienen: `codigo`, `rut_cliente`, `nombre_cliente`. Extra por tipo:

| Tipo | Extra |
|---|---|
| Movil | GB incluidos (entero) |
| Fibra | velocidad en megas (entero) |
| Prepago | saldo (entero) |

**Factura** por plan (sobre los GB consumidos):
- **Movil:** `100 · gb`; si `gb > gbIncluidos`, se suma **`200` por cada GB de sobrepaso**.
- **Fibra:** `30 · gb`.
- **Prepago:** `150 · gb`.

Archivos (CSV coma): `clientes.txt` (`codigo,rut,nombre,tipo,extra`) y `consumos.txt` (`codigo,gb`; si el código se repite, **acumular**).

## Requerimientos

1. Vía **Visitor**: el **total** facturado y el **total facturado a planes Fibra**.
2. Liste cada plan: `TIPO: codigo rut nombre gb GB`.
3. Construya `SistemaFactory.getSistema(tipo)` con **TRES** variantes y responda (1) y (2) con cada una:
   - **0 = Normal:** cuenta todos los GB.
   - **1 = Tope:** los GB se topan en **100** (si consumió más, cuenta 100).
   - **2 = Promoción:** cuenta la **mitad** de los GB (división entera).

## Consideraciones

- **Un cliente = un plan**: si el `rut` ya tiene plan, **omítalo**.
- `List`. CSV coma. I/O solo en App. La política de GB efectivos vive en cada variante de Sistema (Template Method).

## Ejemplo de ejecución (con los `.txt` de esta carpeta)

```
NORMAL
-----------------------------
TotalFibra: 21000.0
TotalGeneral: 29750.0
ListaPlanes:
MOVIL: C1 111 ANA 60 GB
FIBRA: C2 222 BETO 300 GB
PREPAGO: C3 333 CATA 5 GB
FIBRA: C4 444 DANI 400 GB

TOPE
-----------------------------
TotalFibra: 6000.0
TotalGeneral: 14750.0
ListaPlanes:
MOVIL: C1 111 ANA 60 GB
FIBRA: C2 222 BETO 100 GB
PREPAGO: C3 333 CATA 5 GB
FIBRA: C4 444 DANI 100 GB

PROMOCION
-----------------------------
TotalFibra: 10500.0
TotalGeneral: 13800.0
ListaPlanes:
MOVIL: C1 111 ANA 30 GB
FIBRA: C2 222 BETO 150 GB
PREPAGO: C3 333 CATA 2 GB
FIBRA: C4 444 DANI 200 GB
```
CX (rut 111) se omite. C2 acumula 200+100=300. C1 móvil 60>50 incluidos → sobrepaso 10 GB × 200 = +2000 (en NORMAL: 100·60+2000 = 8000).

## Lo nuevo (twist)

- **Tres variantes de Sistema** (Normal/Tope/Promoción) por un mismo `SistemaFactory` (Template Method `gbEfectivos`).
- **Sobrepaso condicional** dentro del `visitar(Movil)`.

## Entregables

- [ ] Diagrama de clases (20%) — incluye `SistemaBase` con sus 3 hijas + Factory.
- [ ] Código (80%): herencia + Visitor + 2 Factory (planes + sistemas) + 3 sistemas + App.
- [ ] .zip a Campus Virtual.

> Compara con `eclipse_telecom/`. Si manejas 3 variantes, el examen real (2) es trivial.
