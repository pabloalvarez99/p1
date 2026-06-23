# Telecomunicaciones — solución del SIMULACRO 5 (3 variantes de Sistema)

Solución de referencia de `aprendizaje/simulacro-recuperativo-5/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío.**

Twist más exigente: **TRES variantes de Sistema** vía un `SistemaFactory` (el examen real tenía 2): Normal (todo), Tope (máx 100 GB), Promoción (mitad). Template Method `gbEfectivos`. Además **sobrepaso condicional** en `visitar(Movil)` (GB sobre los incluidos × 200).

Molde recuperativo: Visitor (`FacturaVisitor`, factura por tipo + filtro Fibra), Factory de planes, join `clientes.txt`+`consumos.txt` con acumulación, unicidad por cliente (rut), I/O en App, `List`, CSV coma, sin ciclos anidados.

Verificado (3 variantes, salida exacta al enunciado): NORMAL 29750/21000, TOPE 14750/6000, PROMOCION 13800/10500.

```bash
cd eclipse_telecom
javac logica/*.java dominio/*.java
java logica.App
```
