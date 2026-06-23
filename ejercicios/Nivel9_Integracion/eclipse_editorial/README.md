# Editorial — solución del SIMULACRO 7 (combinado B: 2 jerarquías + ranking + archivo)

Solución de referencia de `aprendizaje/simulacro-recuperativo-7/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío.**

Combina 3 twists (distintos al simulacro 6):
1. **Dos jerarquías** cruzadas: `Autor` (Novelista/Tecnico/Poeta, con Visitor) + `Libro` (simple), ligadas por `codigoAutor`.
2. **Ranking** por regalía desc (selección directa).
3. **Escribir a archivo** (`reporte.txt`, `BufferedWriter`).

Más: composición (Autor◆──Libro), join 2 archivos, unicidad por rut, regalía polimórfica (factor por tipo), I/O en App, `List`, CSV coma.

Verificado: TotalRegalias 264000, TotalNovelistas 180000, ranking A1>A2>A3 (A1 reúne 2 libros vía join; AX omitido por rut y su libro ignorado).

```bash
cd eclipse_editorial
javac logica/*.java dominio/*.java
java logica.App        # crea reporte.txt (gitignored)
```
