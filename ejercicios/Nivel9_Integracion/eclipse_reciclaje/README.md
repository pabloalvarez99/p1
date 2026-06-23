# Centro de Reciclaje — solución del SIMULACRO recuperativo

Solución de referencia del simulacro `aprendizaje/simulacro-recuperativo/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío (3 h).**

Molde recuperativo completo: Visitor (`PagoVisitor` con filtros + `CodigoLargoVisitor`), Factory de materiales, `SistemaFactory` (Normal/Estricto vía Template Method `kilosEfectivos`), join `materiales.txt`+`entregas.txt` con acumulación, unicidad por proveedor (rut), I/O en App, `List`, CSV coma.

Trampa incluida: **Plástico no usa kilos** (`1000·tipoPET`) — como la moto en el examen real.

Verificado (salida exacta al ejemplo del enunciado): NORMAL total 6600, ESTRICTO total 5000.

```bash
cd eclipse_reciclaje
javac logica/*.java dominio/*.java
java logica.App
```
