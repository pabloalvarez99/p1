# Clínica Veterinaria — solución del SIMULACRO 3 (escribir a archivo)

Solución de referencia de `aprendizaje/simulacro-recuperativo-3/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío.**

Twist nuevo: **escribir el reporte a `reporte.txt`** con `BufferedWriter` (twist #12 del examen real), además de imprimirlo. El reporte se arma una vez (`StringBuilder`) y se usa para pantalla y archivo.

Molde recuperativo: Visitor (`CobroVisitor`, cobro por tipo + filtro perros grandes + conteo), Factory de pacientes, Sistema, join `pacientes.txt`+`consultas.txt` con acumulación, unicidad por dueño (rut), I/O en App, `List`, CSV coma, sin ciclos anidados.

Verificado (pantalla y archivo idénticos): TotalGeneral 83000, perros grandes 10000, conteo 2/1/1.

```bash
cd eclipse_veterinaria
javac logica/*.java dominio/*.java
java logica.App        # crea reporte.txt (gitignored)
```
