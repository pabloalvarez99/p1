# New Jurassic World — EXAMEN REAL 2024 resuelto (estilo prueba)

Solución de referencia del **Problema 2 de la Prueba 2 del 22-jun-2024** (mismo día/mes que tu prueba). Hecha **al estilo exacto del examen**, no de las ayudantías:

- **Visitor obligatorio** (`VisitorDinosaurio`, double dispatch `aceptar`/`visitar`, sin `instanceof`).
- **Toda la I/O en `App`** (Scanner + println). El dominio/Sistema solo calculan y devuelven datos.
- **`List` (una sola lista)**, no arreglo fijo.
- **CSV con coma `,`** (`fauna.txt`), como el examen.
- **Redondeo** del valor final.
- Herencia + clase `Sistema`.

## Lo que pide el enunciado (y dónde se resuelve)

1. **Conteo por hemisferio × especie** → `EstadisticasVisitor` (matriz norte/sur).
2. **Más pesado / alto / veloz** → `EstadisticasVisitor` por selección directa (atributos base).
3. **Mayor tasa de adaptación** (fórmula distinta por especie) → `AdaptacionVisitor`: cada `visitar` aplica la fórmula de esa especie. **Este es el corazón del Visitor.**

Fórmulas (en `AdaptacionVisitor`):
- Tiranosaurio: `peso / altura^cicatrices`
- Triceratops: Helechos → `peso*velocidad/2`; Cicadáceas → `peso*velocidad/3`
- Velociraptor: `distancia / velocidad`
- Brachiosaurus: `(altura − largoCuello) * peso`

## Estructura

```
eclipse_jurassic/
  logica/    App (main, TODA la I/O) · ISistema · VisitorDinosaurio
  dominio/   Dinosaurio + Tiranosaurio/Triceratops/Velociraptor/Brachiosaurus ·
             DinosaurioFactory · EstadisticasVisitor · AdaptacionVisitor · SistemaImpl
  fauna.txt  (raíz del proyecto)
```

## Recrear en Eclipse

1. New Java Project (JRE 17). 2. Packages `logica` y `dominio`. 3. Pega las clases. 4. `fauna.txt` en la raíz. 5. `App` ▸ Run As ▸ Java Application.

## fauna.txt (ejemplo)

```
id,especie,peso,altura,velocidad,region,extra
1,tiranosaurio,8000,5.5,30,norte,3
...
```
(`extra` = cicatrices | planta | distancia | largoCuello, según la especie)

## Salida esperada (con el fauna.txt incluido)

```
=== Conteo por hemisferio ===
Norte -> Tiranosaurio: 2, Triceratops: 0, Velociraptor: 1, Brachiosaurus: 0
Sur -> Tiranosaurio: 0, Triceratops: 1, Velociraptor: 0, Brachiosaurus: 1
=== Records ===
Mas pesado: #4 Brachiosaurus (30000.0 kg)
Mas alto: #4 Brachiosaurus (12.0 m)
Mas veloz: #3 Velociraptor (60.0 km/h)
=== Adaptacion ===
Mayor tasa de adaptacion: #2 Triceratops (75000.0)
```

## Terminal (opcional)

```bash
cd eclipse_jurassic
javac logica/*.java dominio/*.java
java logica.App
```

> Este es el molde más fiel a tu prueba: Visitor + I/O en App + List + coma. Recréalo de memoria hasta que salga solo. Ver análisis completo en `../../../aprendizaje/examen-real-analisis.md`.
