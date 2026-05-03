# p1-POO — Bitácora

## 2026-05-03

- Setup inicial del repo con stack estándar de trabajo.
- Creado `CLAUDE.md` (instrucciones proyecto + integración Obsidian Mind Vault).
- Creado `tasks/todo.md` y `tasks/lessons.md`.
- Registrado en vault: `reference/p1-POO Architecture.md`.
- Stack confirmado: Java puro, sin build tool, ejercicios POO por niveles.
- Sin cambios en código fuente.

## 2026-05-03 — Extensión ejercicios 31-48 (dificultad creciente)

- Agregados 18 nuevos ejercicios (3 por nivel) que continúan la progresión.
- **N1 (31-33)**: Matriz 2D + estadísticas (delegación de loops), Insertar ordenado + búsqueda binaria, Histograma + Top K (selección sin sort).
- **N2 (34-36)**: Trabajador abstracto con reporte por tipo (sin instanceof), Vehículos heterogéneos con top-N por valor depreciado, Pago abstracto + Boleta agregando heterogéneos.
- **N3 (37-39)**: Edificio→Pisos→Deptos (composición 3 niveles), Ajedrez 8x8 con piezas polimórficas (cada pieza sabe su movimiento), Hotel con reservas y validación de overlap por rango.
- **N4 (40-42)**: CSV con sentinel `-` (campos opcionales), Header N + bloques con header anidado (categorías→items), Join transitivo entre 3 archivos (autores↔libros↔préstamos).
- **N5 (43-45)**: Menú con submenú anidado (volver con 0), CRUD con undo de última operación (patrón Command rudimentario), Parser comandos línea-a-línea estilo REPL.
- **N6 (46-48)**: Biblioteca con multas (Libro abstracto + tipos no prestables, Fecha con diferenciaEnDias), Zoológico (compatibilidad por dieta + consumo polimórfico), Torneo de fútbol (acumular stats + tabla por selección directa).
- Datos de soporte creados: `Nivel4/data/empleados.txt`, `catalogo.txt`, `autores.txt`, `libros.txt`, `prestamos.txt`. `Nivel6/data/socios.txt`, `libros_bib.txt`, `prestamos_bib.txt`, `animales.txt`, `recintos.txt`, `equipos.txt`, `partidos.txt`.
- README de `ejercicios/` actualizado con tabla nueva + listado avanzado.
- Pendiente: estos son enunciados con TODO, no implementaciones. Verificación = compilar + correr cada uno tras resolver. Por ahora solo se compila estructura — no afecta los ejercicios anteriores.
