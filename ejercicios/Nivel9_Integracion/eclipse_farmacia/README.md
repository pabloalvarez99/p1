# Farmacia — solución del SIMULACRO 9 (reporte agrupado por tipo)

Solución de referencia de `aprendizaje/simulacro-recuperativo-9/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío.**

Wrinkle nuevo: **reporte agrupado por tipo con subtotales** (estilo Property Boss real). `IngresoVisitor` mantiene un bucket por tipo (genéricos/marca/controlados) y la App imprime cada subtotal + total.

Molde recuperativo: Visitor (buckets por tipo), Factory de medicamentos, `SistemaFactory` (Normal/Mayorista, Template Method `unidadesEfectivas`), join `medicamentos.txt`+`ventas.txt` con acumulación, código único, I/O en App, `List`, CSV coma. Controlado con recargo 50% polimórfico (`ingreso()` sobreescrito).

Verificado: NORMAL gen 19000/marca 12000/controlado 9000/total 40000; MAYORISTA controlado 0/total 31000 (M3 2<5→0; M1 dup omitido; M2 acumulado 8).

```bash
cd eclipse_farmacia
javac logica/*.java dominio/*.java
java logica.App
```
