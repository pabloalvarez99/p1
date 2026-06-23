# Granja Productiva — solución del SIMULACRO 8 (promedio en Visitor)

Solución de referencia de `aprendizaje/simulacro-recuperativo-8/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío.**

Wrinkle nuevo: **promedio vía Visitor** — `ValorVisitor` acumula suma de unidades + conteo y devuelve `suma/conteo` (distinto de solo totalizar).

Molde recuperativo: Visitor (valor total + vacas + promedio), Factory de animales, `SistemaFactory` (Normal/Certificado, Template Method `produccionEfectiva`), join `animales.txt`+`producciones.txt` con acumulación, unicidad por dueño, I/O en App, `List`, CSV coma.

Verificado: NORMAL 25000/7000/18.0, CERTIFICADO 23000/5000/17.0 (AN4 4<5 → 0; ANX omitido; AN2 acumulado 50; promedio sobre los 4 animales).

```bash
cd eclipse_granja
javac logica/*.java dominio/*.java
java logica.App
```
