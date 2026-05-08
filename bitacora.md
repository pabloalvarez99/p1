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

## 2026-05-08 — Taller 02 (Pokémon) implementado

- 6 clases en `Taller 02/`: `Pokemon`, `Lider`, `MiembroAltoMando`, `Jugador`, `TablaTipos`, `Juego` (main).
- Lectura: `Pokedex.txt`, `Habitats.txt`, `Gimnasios.txt`, `Alto Mando.txt`, `Registros.txt` (este último opcional, formato `apodo;ultimaMedalla` + `nombre;estado` por línea).
- Escritura: `BufferedWriter` sobre `Registros.txt` en opciones 7/8.
- Menú inicial (Continuar/Nueva/Salir) + menú principal 8 opciones según spec.
- Combate: suma stats jugador × `TablaTipos.efectividad(tipoJ, tipoR)` vs suma rival. Atacante = jugador (rival no ataca, igual que ejemplo del enunciado). Perdedor → debilitar.
- Captura aleatoria por % usando acumulador (`rnd.nextDouble() * total` → primer pokemon cuyo acumulado supere). No duplicados por nombre.
- Equipo = primeros 6 de la lista del jugador. PC permite swap por índices. `intercambiar(a,b)` lo hace.
- Restricciones: no saltar gimnasios (índice anterior debe estar derrotado), Alto Mando exige 8 medallas, sin acceso a PC durante Alto Mando, secuencia consecutiva.
- Verificado: `javac *.java` compila sin warnings. Probado:
  - `2/Test/8` → `Registros.txt` queda `Test;none\n`.
  - `1/2/1/1/1/8` → captura Magikarp en Lago, equipo muestra `Magikarp|Agua|Stats totales: 200`.
  - `1/4/1/1` → desafío a EmmaLaArdillaRabiosa, Magikarp 200 vs Minun 385 → Minun gana, Magikarp queda Debilitado.
- Tabla de tipos: matriz 18×18 idéntica al enunciado. Lookup por índice (`idx(tipo)` → array lineal).
- Lección: `Scanner.nextLine()` lanza `NoSuchElementException` cuando se acaba stdin en pruebas con pipe → no romper código, es prueba mal armada.
- Lección: encoding consola Windows muestra `Montaña` como `Monta�a` en stdout, pero `equals` interno funciona porque ambos lados leen del mismo encoding del archivo.
- Pendiente: Modelo de Dominio + Diagrama de Clases en PDF en raíz del repo (entregable de pauta, fuera de scope de código).
- Commit: `51b8c5c` — pushed a `origin/master`.
