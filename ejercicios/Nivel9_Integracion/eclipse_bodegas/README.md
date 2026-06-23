# Bodegas — solución del mock recuperativo (transferencia)

Solución de referencia de `aprendizaje/mocks/mock-recuperativo-bodegas.md`. **Mismo molde que el examen real** (`eclipse_estacionamiento`) en dominio distinto, para probar que dominas el patrón y no el ejemplo.

Mecánicas (idénticas al recuperativo):
- **Visitor** `CostoVisitor` (costos + filtros: fragiles nivel>2, refrigerados temp<0) + `CodigoLargoVisitor`.
- **Factory** de paquetes + **`SistemaFactory`** (Normal / Alternativo vía Template Method `diasEfectivos`; alternativo: dias<3 → 0).
- **Join** `paquetes.txt` + `almacenamiento.txt` por código, **acumular** días. **Unicidad por dueño** (rut).
- I/O en App, `List`, CSV coma, sin ciclos anidados.

Verificado (salida exacta al esperado del mock): NORMAL 1500/400/2900, ALTERNATIVA 1500/0/2500.

```bash
cd eclipse_bodegas
javac logica/*.java dominio/*.java
java logica.App
```

> Úsalo SOLO para corregir después de resolver el mock en frío. Recréalo de memoria como práctica de transferencia.
