# Estacionamiento UCN — EXAMEN RECUPERATIVO real resuelto (TU PRÓXIMA PRUEBA)

Solución del **Examen Recuperativo del 8-jul-2024** (`Material Pruebas Pasadas/Recas`). Es el examen para el que te preparas. Resuelto al estilo real y **verificado** (reproduce el formato del ejemplo del PDF con datos limpios).

## Patrones / mecánicas (todo lo que evalúa)

- **Visitor obligatorio** (puntos 1 y 2): `GananciaVisitor` (ganancias con filtros) + `PatenteLargaVisitor` (patente más larga con empates). Double dispatch, sin `instanceof`.
- **Factory de vehículos**: `VehiculoFactory` (auto/camion/moto).
- **`SistemaFactory` de SISTEMAS** ← lo nuevo: `getSistema(0)`=Normal, `getSistema(1)`=Alternativo. Dos `ISistema` que comparten operaciones; difieren solo en `minutosEfectivos` (Template Method). El alternativo cuenta 0 si `minutos < 10`.
- **Join de 2 archivos**: `vehiculos.txt` + `estacionamiento.txt` cruzados por patente; **acumular** minutos si la patente se repite.
- **Unicidad por dueño**: si un `rut` ya tiene vehículo, el nuevo se **omite** (`Set<String> ruts`).
- **I/O solo en App**, `List`, CSV con **coma**, sin ciclos anidados, herencia, javadoc en operaciones.

## Fórmulas de precio (en `GananciaVisitor`)

- Auto: `27 · asientos · minutos / 5`
- Camión (ton = kilos/1000): si `ton ≥ 2` → `30 · min · ton / 3`; si `ton < 2` → `28 · min · ton / 4`
- Moto: `10 · cilindrada` (¡no usa minutos!)

Consultas punto 1: ganancia de autos con `>6` asientos, camiones con `<2` ton, y total.

## ⚠️ Trampa "patente con más letras"

El enunciado dice "más **letras**", pero el ejemplo oficial muestra empate entre `XY12345` (2 letras) y `AUX3993` (3 letras) → solo cuadra si se compara por **largo total** (7 = 7). Esta solución usa `length()`. **El lunes confírmalo**: si piden letras alfabéticas estrictas, cambia `considerar()` a contar solo letras. Tenlo identificado.

## Estructura

```
eclipse_estacionamiento/
  logica/    App (I/O) · ISistema · VisitorVehiculo
  dominio/   Vehiculo + Auto/Camion/Moto · VehiculoFactory ·
             GananciaVisitor · PatenteLargaVisitor ·
             SistemaBase + SistemaNormal/SistemaAlternativo · SistemaFactory
  vehiculos.txt · estacionamiento.txt
```

## Salida (datos de ejemplo de aquí — verificada)

> Los montos del PDF son para el `.txt` oculto de Campus Virtual. Estos son para los datos de ejemplo incluidos; el **formato** y la **lógica** son los del examen.

```
NORMAL
-----------------------------
GananciaAutosMasSeisAsientos: 486.0
GananciaCamionesMenosDosToneladas: 42.0
GananciaTotal: 3588.0
PatentesMasLargas: XY12345 AUX3993
ListaVehiculosConDuenos:
AUTO: XY12345 1111 JUAN 9 minutos
CAMION: AUX3993 2222 XIMENA 4 minutos
MOTO: LP12 3333 FRAN 170 minutos
CAMION: CD5678 4444 PEDRO 2 minutos

ALTERNATIVA
-----------------------------
GananciaAutosMasSeisAsientos: 0.0
GananciaCamionesMenosDosToneladas: 0.0
GananciaTotal: 3000.0
PatentesMasLargas: XY12345 AUX3993
ListaVehiculosConDuenos:
AUTO: XY12345 1111 JUAN 0 minutos
CAMION: AUX3993 2222 XIMENA 0 minutos
MOTO: LP12 3333 FRAN 170 minutos
CAMION: CD5678 4444 PEDRO 0 minutos
```

Demuestra: ZZ999 (2º vehículo de JUAN) **omitido**; LP12 minutos **acumulados** (100+70=170); alternativa pone 0 a `<10` min (la moto no cambia).

## Recrear en Eclipse / terminal

```bash
cd eclipse_estacionamiento
javac logica/*.java dominio/*.java
java logica.App
```

> Recréalo **de memoria** hasta que salga solo. Es tu examen. Prep completa: `../../../aprendizaje/examen-recuperativo.md`.
