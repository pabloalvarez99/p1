# Festival de Bandas — solución del mock recuperativo #2 (con ranking)

Solución de referencia de `aprendizaje/mocks/mock-recuperativo-festival.md`. Molde recuperativo + **2 mecánicas nuevas** respecto a `eclipse_estacionamiento`:

- **Visitor que MUTA**: `CachetVisitor` calcula el cachet por tipo y lo **guarda** en cada banda (`setCachet`), además de acumular totales con filtro (rock ruidosas).
- **Ranking por selección directa**: `SistemaBase.ranking()` ordena por `getCachet` desc sin `Collections.sort` y sin ciclo anidado (`indiceMax` extraído).

Resto = igual al recuperativo: Factory de bandas + `SistemaFactory` (Normal/Reducido vía Template Method `minutosEfectivos`), join `bandas.txt`+`presentaciones.txt` con acumulación, unicidad por manager (rut), I/O en App, `List`, CSV coma.

Verificado (salida exacta al mock): NORMAL total 5950, REDUCIDO total 5200.

```bash
cd eclipse_festival
javac logica/*.java dominio/*.java
java logica.App
```

> Úsalo SOLO para corregir tras resolver el mock en frío.
