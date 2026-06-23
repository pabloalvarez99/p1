# Misiones en paquetes — Factory + Strategy + Visitor (estructura Eclipse)

El caso **3-patrones** completo (el más probable en Prueba 2), separado en `logica`/`dominio` como el curso. Espejo de la Ayudantía 11 real. Misma lógica que `../Ejercicio63`, en formato Eclipse.

## Estructura

```
eclipse_misiones/
  logica/    ISistema · EstrategiaPlanificacion · VisitorMision · App (main)
  dominio/   Mision + Exploracion/Investigacion/Colonizacion · MisionFactory ·
             EstrategiaPorRiesgo/Recursos/Tiempo · EstrategiaSelector · EstadisticasVisitor · SistemaImpl
  misiones.txt   (raíz del proyecto)
```

Los 3 patrones, dónde viven:
- **Factory** → `dominio/MisionFactory` (crea la misión por tipo).
- **Strategy** → interfaz `logica/EstrategiaPlanificacion` + concretas en `dominio` + `dominio/EstrategiaSelector` (elige según reglas).
- **Visitor** → interfaz `logica/VisitorMision` + `dominio/EstadisticasVisitor` (double dispatch, `aceptar`/`visitar`).

## Recrear en Eclipse (igual que `../eclipse_banco`)

1. New Java Project (JRE 17+). 2. Packages `logica` y `dominio`. 3. Pega las clases. 4. `misiones.txt` en la raíz. 5. `App` (paquete `logica`) → Run As ▸ Java Application.

## Salida esperada

```
=== Planificacion ===
[Riesgo] Mision Marte evaluada por peligro.
[Recursos] Mision Europa optimiza recursos.
[Recursos] Mision Luna optimiza recursos.
=== Estadisticas ===
Exploracion: 1, Investigacion: 1, Colonizacion: 1
Presupuesto total: $130000.0
```

## Terminal (opcional)

```bash
cd eclipse_misiones
javac logica/*.java dominio/*.java
java logica.App
```

> Junto con `../eclipse_banco` (Factory+Visitor) tienes los DOS moldes en paquetes: 2-patrones y 3-patrones. Cualquier Prueba 2 es una variación de estos.
