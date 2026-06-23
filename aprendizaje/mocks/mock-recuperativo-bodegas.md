# Mock Recuperativo — Gestión de Bodegas (sit cold, 3 h)

> Mismo molde que tu examen (Estacionamiento UCN), dominio distinto. Resuélvelo EN FRÍO sin mirar `eclipse_estacionamiento`. Compila, corre, compara con la salida esperada. Solución de referencia (mira SOLO después): `../../ejercicios/Nivel9_Integracion/eclipse_bodegas/` (verificada, salida exacta).

## Enunciado

Una empresa gestiona el almacenamiento de **paquetes** en sus bodegas. Hay 3 tipos: **Fragil**, **Refrigerado**, **Estandar**.

Todos los paquetes tienen: `codigo`, `rut_dueño`, `nombre_dueño`, y una característica extra según tipo:

| Tipo | Extra |
|---|---|
| Fragil | nivel de fragilidad (entero) |
| Refrigerado | temperatura en °C (decimal, puede ser negativa) |
| Estandar | volumen en m³ (decimal) |

**Costo de almacenamiento** (por paquete):
- Fragil: `100 · nivelFragilidad · dias`
- Refrigerado: si `temp < 0` → `200 · dias`; si `temp ≥ 0` → `150 · dias`
- Estandar: `50 · volumen` (no depende de días)

Archivos:
- `paquetes.txt`: `codigo,rut,nombre,tipo,extra`
- `almacenamiento.txt`: `codigo,dias` — si un código se repite, **acumular** los días.

## Requerimientos

1. Total de dinero, vía **Visitor**:
   a. Paquetes Fragiles con nivel de fragilidad `> 2`.
   b. Refrigerados con temperatura `< 0`.
   c. Total de todos.
2. El/los `codigo` con **más caracteres** (empates: mostrar todos) — vía Visitor.
3. Listar cada paquete: `TIPO: codigo rut nombre dias`.
4. Versión alternativa del Sistema vía `SistemaFactory.getSistema(tipo)` (0 = normal, 1 = alternativo): el alternativo **no cuenta** (0 días) los paquetes con `dias < 3`; igual aparecen en la lista. Responde (1),(2),(3) con ambos.

## Reglas (= examen real)

- **Visitor obligatorio** para (1) y (2). **Factory** de paquetes + **SistemaFactory** de sistemas.
- Herencia + clase Sistema. **I/O solo en App.** `List`. **CSV con coma.** Sin ciclos anidados. javadoc en operaciones.
- **Un dueño = un paquete**: si el `rut` ya tiene paquete, **omitir** el nuevo.

## Datos de ejemplo

`paquetes.txt`
```
PKG1,111,ANA,fragil,3
PKG2,222,BETO,refrigerado,-5
PKG300,333,CATA,estandar,8
PKG400,444,DANI,refrigerado,4
PKGX,111,ANA,fragil,1
```
`almacenamiento.txt`
```
PKG1,5
PKG2,1
PKG2,1
PKG300,10
PKG400,4
```
(`PKGX` se omite: el rut 111 ya tiene `PKG1`. `PKG2` acumula 1+1 = 2 días.)

## Salida esperada

```
NORMAL
-----------------------------
TotalFragilesNivelMayor2: 1500.0
TotalRefrigeradosTempBajo0: 400.0
TotalGeneral: 2900.0
CodigosMasLargos: PKG300 PKG400
ListaPaquetes:
FRAGIL: PKG1 111 ANA 5 dias
REFRIGERADO: PKG2 222 BETO 2 dias
ESTANDAR: PKG300 333 CATA 10 dias
REFRIGERADO: PKG400 444 DANI 4 dias

ALTERNATIVA
-----------------------------
TotalFragilesNivelMayor2: 1500.0
TotalRefrigeradosTempBajo0: 0.0
TotalGeneral: 2500.0
CodigosMasLargos: PKG300 PKG400
ListaPaquetes:
FRAGIL: PKG1 111 ANA 5 dias
REFRIGERADO: PKG2 222 BETO 0 dias
ESTANDAR: PKG300 333 CATA 10 dias
REFRIGERADO: PKG400 444 DANI 4 dias
```

Cómo salen los números (NORMAL): Fragil PKG1 = 100·3·5 = 1500; Refrig PKG2 (−5<0) = 200·2 = 400; Estandar PKG300 = 50·8 = 400; Refrig PKG400 (4≥0) = 150·4 = 600. Total = 2900. (ALTERNATIVA: PKG2 con 2 días <3 → 0, así Refrig<0 baja a 0 y el total a 2500.)

## Rúbrica (100)

| Criterio | Pts |
|---|---|
| Herencia `Paquete` + 3 tipos + `aceptar` | 12 |
| `PaqueteFactory` (switch + default throw) | 12 |
| **`SistemaFactory`** (Normal/Alternativo, Template Method) | 18 |
| **Visitor** ganancias con filtros + Visitor código más largo | 25 |
| Join 2 archivos + acumular + unicidad por dueño | 18 |
| I/O en App · List · coma · sin ciclos anidados · javadoc | 15 |

**≥90 = listo para el recuperativo.** Si fallas una mecánica, vuelve a `eclipse_estacionamiento` y repite.
