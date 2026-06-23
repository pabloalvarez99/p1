# Mock Recuperativo #2 — Festival de Bandas (con RANKING)

> 2º mock del molde recuperativo, dominio nuevo + **twist nuevo: ranking por selección + Visitor que MUTA**. Siéntalo EN FRÍO. Solución verificada: `../../ejercicios/Nivel9_Integracion/eclipse_festival`.

## Enunciado

Un festival gestiona **bandas**. Tipos: **Rock**, **Jazz**, **Electronica**. Cada banda tiene `id`, `rut_manager`, `nombre_manager`, y un extra: Rock → decibeles (int); Jazz → integrantes (int); Electronica → bpm (int).

**Cachet** (lo que cobra la banda):
- Rock: si `decibeles ≥ 100` → `60 · minutos`; si no → `50 · minutos`
- Jazz: `45 · minutos`
- Electronica: `1000` (fijo, no depende de minutos)

Archivos (CSV coma): `bandas.txt` (`id,rut,nombre,tipo,extra`) y `presentaciones.txt` (`id,minutos`; si el id se repite, **acumular**).

## Requerimientos

1. Vía **Visitor**: total del cachet de **Rock ruidosas** (decibeles ≥ 100) y total general.
2. **Ranking** de bandas por cachet **descendente** (selección directa, sin `sort`, sin ciclo anidado).
3. Listar cada banda con su manager, minutos y cachet.
4. `SistemaFactory.getSistema(tipo)`: 0 = Normal; 1 = Reducido (las presentaciones con `minutos < 20` cuentan como 0). Responder (1)(2)(3) con ambos.

## Reglas (= recuperativo)

- **Visitor** + **Factory** de bandas + **SistemaFactory**. Herencia + Sistema. I/O en App. `List`. Sin ciclos anidados. javadoc.
- **Un manager = una banda**: si el `rut` ya tiene banda, **omitir**.
- Twist: el Visitor **guarda** el cachet en cada banda (visitor que muta) → luego el ranking ordena por ese valor.

## Datos

`bandas.txt`
```
B1,111,ANA,rock,120
B2,222,BETO,jazz,5
B3,333,CATA,electronica,128
B4,444,DANI,rock,90
BX,111,ANA,jazz,3
```
`presentaciones.txt`
```
B1,40
B2,30
B2,10
B3,50
B4,15
```
(`BX` se omite: rut 111 ya tiene B1. `B2` acumula 30+10 = 40.)

## Salida esperada

```
NORMAL
-----------------------------
TotalRockRuidosas: 2400.0
TotalGeneral: 5950.0
RankingPorCachet:
1. B1 2400.0
2. B2 1800.0
3. B3 1000.0
4. B4 750.0
ListaBandas:
ROCK: B1 111 ANA 40 min cachet 2400.0
JAZZ: B2 222 BETO 40 min cachet 1800.0
ELECTRONICA: B3 333 CATA 50 min cachet 1000.0
ROCK: B4 444 DANI 15 min cachet 750.0

REDUCIDO
-----------------------------
TotalRockRuidosas: 2400.0
TotalGeneral: 5200.0
RankingPorCachet:
1. B1 2400.0
2. B2 1800.0
3. B3 1000.0
4. B4 0.0
ListaBandas:
ROCK: B1 111 ANA 40 min cachet 2400.0
JAZZ: B2 222 BETO 40 min cachet 1800.0
ELECTRONICA: B3 333 CATA 50 min cachet 1000.0
ROCK: B4 444 DANI 0 min cachet 0.0
```
Cuentas (NORMAL): B1 rock ruidosa 60·40=2400; B2 jazz 45·40=1800; B3 electronica 1000; B4 rock 50·15=750. Total 5950. (REDUCIDO: B4 con 15<20 → 0.)

## Rúbrica (100)

| Criterio | Pts |
|---|---|
| Herencia `Banda` + 3 tipos + `aceptar` | 12 |
| `BandaFactory` + `SistemaFactory` (Normal/Reducido) | 18 |
| **Visitor** que calcula+guarda cachet + totales con filtro | 22 |
| **Ranking** por selección directa (sin sort, sin ciclo anidado) | 18 |
| Join + acumular + unicidad por manager | 15 |
| I/O en App · List · coma · javadoc | 15 |

**≥90 = dominas el molde con ranking.** Lo nuevo vs Estacionamiento: ranking + visitor que muta. Si te cuesta, repasa `eclipse_estacionamiento` primero.
