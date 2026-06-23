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

## 2026-06-19 — Blueprint 90 días + banco Prueba 2 (interfaces + patrones)

- Objetivo del alumno: 6+ h/día, partir desde OOP básico, **aprobar Prueba 1 + Prueba 2 (nivel top 1%)** en 90 días (hoy → ~2026-09-17).
- Recon: repo remoto `Claptzzz/Ayudantias-POO` mapeado. Confirma curso en 2 mitades — Prueba 1 (fundamentos→archivos→menús, ya cubierto en `ejercicios/Nivel1-6`) y Prueba 2 (interfaces + capas `dominio`/`logica` + patrones Factory/Strategy/Visitor/Singleton). Test bank = `Material Pruebas Pasadas/` + ayudantías 2025-I/II + 2026-I.
- Idioma del curso extraído de fuente real: Factory con `switch` expr + `default -> throw`; Visitor con `aceptar(v)`/`visitar(this)` (double dispatch, overload por concreta); Strategy interfaz 1-método + `Selector.seleccionar(...)`; capas `logica` (interfaces+App) / `dominio` (impls).
- Creado `aprendizaje/blueprint-90dias.md` — motor diario 6h (R/A/B/C/D/E), 4 pilares (recall/spaced/interleaving/Feynman), arco de 5 fases con gates, rúbrica top-1%, reglas no negociables.
- Creado `aprendizaje/flashcards.md` — mazo SRS sembrado (12 declarativas + 7 procedurales), intervalos 1·3·7·16·35.
- Nuevos niveles de banco:
  - `Nivel7_Interfaces_Arquitectura/` — README (10 enunciados) + `Ejercicio49_ISistema_Impl` (resuelto).
  - `Nivel8_Patrones/` — README (13 enunciados) + 4 resueltos: `50_Singleton_Banco`, `51_Factory_Cuentas`, `52_Strategy_Despacho`, `53_Visitor_Cuentas`.
- Verificado: `javac` (JDK 21) compila los 5; salida de cada uno coincide con "salida esperada" del header. Visitor: 900/1700/3500, total 6100.
- Pendiente (rollout en `tasks/todo.md`): más variantes por patrón (Logger, Figuras, Orden), `Nivel9_Integracion` (Factory+Strategy+Visitor por capas), `error-log.md`, anclar fechas reales de prueba.

## 2026-06-19 — Cierre sesión (consolidación, 2ª pasada)

Sesión autónoma "non-stop". Entregado kit de aprendizaje completo + banco verificado. **25 ejercicios .java nuevos compilan y corren (JDK 21), salida verificada contra header.**

Inventario final:
- `aprendizaje/`: `README` (índice), `blueprint-90dias`, `calendario` (D1-30 detallado), `diagnostico`, `patrones-guia`, `flashcards` (SRS), `error-log`, `mocks/{mock-prueba1, mock-prueba2}`.
- `ejercicios/Nivel0_OOP_Basico/`: README + 5 demos resueltos (clase, encapsulación, static, herencia, polimorfismo).
- `ejercicios/Nivel7_Interfaces_Arquitectura/`: README + 49,59,60,61 (ISistema/Impl, IRepositorio, IPila, ICola).
- `ejercicios/Nivel8_Patrones/`: README + 50-58, 64-67 (13: Singleton/Factory/Strategy/Visitor en varios dominios).
- `ejercicios/Nivel9_Integracion/`: README + 62 (banco), 63 (misiones), 68 (zoo) + `data/{cuentas,misiones,zoo}.txt`.

Commits (origin/master, pushed): `72fcf19` (blueprint+N7/8) · `c2ea5b1` (N8 54-58) · `b9c7986` (N7 59-61) · `ced5656` (N9 62-63) · `c321d64` (docs guía/error-log/diagnóstico) · `57d7ee9` (N8 64-67) · `c1756ae` (mocks) · `214dce6` (N9 68 zoo) · `d76c852` (calendario+índice) · `cd2ab14` (Nivel0).

Verificación: cada nivel compila con `javac *.java` sin colisiones de clases (nombres únicos por carpeta). Idioma de patrones validado contra `Claptzzz/Ayudantias-POO` (Factory switch-expr + default throw, Visitor aceptar/visitar double dispatch, Strategy + Selector, capas dominio/logica).

Lección: en banco de un archivo por ejercicio, los nombres de clases helper deben ser únicos en toda la carpeta o `javac *.java` falla con `duplicate class`. Convención adoptada: sufijos (V) o dominios distintos.

Pendiente real: usuario debe dar fechas reales de Prueba 1/2 → re-anclar `calendario.md` y fases del blueprint.

## 2026-06-19 — PIVOTE: prueba LUNES 22 (modo cram)

- Dato nuevo: la prueba es el **lunes 2026-06-22** (hoy viernes). Plan 90 días → segundo plano. Foco: APROBAR.
- Asunción: Prueba 2 (patrones), por el énfasis del alumno en Singleton/Factory/Strategy/Visitor.
- Creado kit cram (`aprendizaje/`): `cram-fin-de-semana.md` (plan hora a hora vie→lun), `plantilla-prueba2.md` (esqueleto memorizable), `chuleta-mental.md` (7 fragmentos cold), `drills-cronometrados.md` (tracker). README del kit con banner PRUEBA LUNES al tope.
- Banco P2 ampliado a **7 sistemas resueltos** en `Nivel9_Integracion`: 62 banco, 63 misiones, 68 zoo, 72 plantilla mínima, 73 universidad, 74 tienda, 75 inventario-con-menú. Todos compilan/corren, salida verificada. 75 probado con stdin piped (guarda `hasNextLine`).
- Commits pushed esta tanda: `46f4a5f` (cram kit), `127b221` (73,74), `d37e315` (75).
- Estrategia del alumno: estudiar 62/63/68 → reescribir en frío → sentar `mocks/mock-prueba2.md` y `mock-prueba2-rpg.md` → memorizar esqueleto (`plantilla-prueba2`) → dormir bien domingo.

## 2026-06-19 — Banco saturado (cierre tanda cram)

- **41 `.java` nuevos** verificados (compilan/corren JDK 21, salida exacta): Nivel0 (5), Nivel7 (4), Nivel8 (16), Nivel9 (16).
- **Nivel9 = 16 sistemas Prueba-2** cubriendo todo combo de patrones + los 12 twists de `aprendizaje/twists-prueba2.md` en forma resuelta:
  - 62 banco · 63 misiones · 68 zoo · 72 plantilla mínima · 73 universidad · 74 tienda · 75 inventario-menú · 76 hospital · 77 streaming · 78 flota · 79 torneo(ranking) · 80 concierto · 81 cursos(join 2 archivos) · 82 banco(singleton) · 83 RRHH(sentinel) · 84 ventas(escribir archivo).
- **9 mocks + índice** en `aprendizaje/mocks/` (P1 + 8 P2, dos con twist: banco-b "tipo no participa", hotel "overlap").
- Twists cubiertos 12/12: tipo-no-participa, filtro, top-N/ranking, validación/overlap, join, strategy-por-reglas, visitor-muta-vs-lee, menú, sentinel, singleton-sistema, escribir-archivo, dos-archivos.
- Convención banco: 1 archivo por ejercicio, nombres de clase únicos por carpeta (sufijos/dominios distintos) → `javac *.java` por nivel sin `duplicate class`.
- 26 commits en la sesión, todos pushed a `origin/master`. Banco saturado: nuevos sistemas repetirían formas ya cubiertas con otro dominio.

## 2026-06-19 — Soluciones de referencia de los 9 mocks

- `aprendizaje/mocks/soluciones/` — una solución por mock, cada una en su carpeta aislada (`parking, gimnasio, aerolinea, restaurante, biblioteca, rpg, banco, hotel, refugio`) + su `.txt` de datos + README "mira-solo-después-de-intentar".
- **9/9 compilan y corren (JDK 21); salida idéntica a la "salida esperada" del mock** (verificado en sweep final).
- Fixes de consistencia en mocks al escribir las soluciones: `mock-prueba2-rpg` (faltaba línea de daño de Bjorn) y `mock-prueba1` (salida esperada alineada al output real con stdin por pipe; menú se reimprime cada vuelta).
- Gotcha: interés `saldo*1.05` en double → artefacto float (`1050.0000000000001`); fix = redondear `Math.round(x*100)/100.0` en el visitor.

## 2026-06-19 — Auto-corrector + pivote a flujo Eclipse

- `aprendizaje/mocks/check.ps1` (corrector CLI opcional, PASS/FAIL+diff, verificado) + `esperado.txt` golden por mock (útiles para comparar a ojo en consola Eclipse).
- **Dato clave del alumno:** trabaja en **Eclipse (Java/Oracle) recreando los ejercicios de cero**, no desde terminal → tooling CLI tiene bajo fit. Guardado en memoria (`eclipse-from-scratch-workflow`).
- **Pivote:** `ejercicios/Nivel9_Integracion/eclipse_banco/` = el banco SEPARADO en paquetes `logica`/`dominio` + `App`, con guía paso a paso para recrearlo en Eclipse. Verificado: `javac logica/*.java dominio/*.java` + `java logica.App` → salida exacta ($7500.0).
- Lección: para este alumno, entregar referencias en paquetes + copy-paste-ready + "salida esperada" para eyeball, no scripts.

## 2026-06-19 — Anclaje a EXÁMENES REALES (lo más valioso)

- Bajé y leí las 2 Pruebas 2 reales del remoto (`Material Pruebas Pasadas/Segundas Pruebas`): **2024-06-22 New Jurassic World** y **2023-12-09 Property Boss + Hotel EIC**. Esto corrige supuestos que venían de las ayudantías.
- **Hallazgos que corrigen el material** (ver `aprendizaje/examen-real-analisis.md`): CSV con **coma** (no `;`); **`List` permitido** (arreglos fijos = regla P1); **I/O solo en App**; **sin gets/sets de más**; **Visitor = obligatorio**, Singleton = el Sistema, Factory = crear tipos; Ruteo (Singleton+Factory+**Swing**) ≈30%; diagrama en papel; export `.zip`.
- Resueltos al estilo real (paquetes, verificados):
  - `ejercicios/Nivel9_Integracion/eclipse_jurassic/` — Visitor (examen 2024). Cálculos chequeados a mano.
  - `ejercicios/Nivel9_Integracion/eclipse_hotel/` — Singleton+Factory (examen 2023). **Salida idéntica al PDF** (Ganancia 120000).
- Nuevos docs: `aprendizaje/examen-real-analisis.md`, `aprendizaje/ruteo-guia.md` (con ruteo 2024 resuelto: paridad RUT→Factory, GUI dibujada, B5 listener, DO_NOTHING_ON_CLOSE).
- Memoria persistida: `prueba2-real-conventions` (convenciones reales que mandan sobre ayudantías).
- Commits: `10a7d2d` (jurassic+análisis), `e28e289` (ruteo), `b713a96` (hotel).

## 2026-06-19 — Trilogía de exámenes reales completa + guías de los 3 componentes

- `aprendizaje/diagrama-clases-guia.md` — el diagrama en papel (15-20%): notación UML + diagramas ASCII resueltos de Jurassic y Hotel.
- `aprendizaje/dia-de-prueba.md` — playbook de las 3 horas (orden, reparto de tiempo, árbol de decisión, anti-pánico).
- `ejercicios/Nivel9_Integracion/eclipse_propiedades/` — **Property Boss (examen 2023)**: 2 visitors (sin/con admin) con fórmulas condicionales por tipo + atributos opcionales + parseo PXX (505→piso 5). Verificado a mano (10/10 montos exactos). Nota: números del PDF son para datos ocultos; estos son para datos de ejemplo propios.
- Cobertura: los 3 componentes calificados (ruteo 30%, diagrama 20%, sistema) + los 3 problemas reales resueltos (Jurassic Visitor, Hotel Singleton+Factory, Property Boss Visitor-condicional).
- 4 sistemas en paquetes Eclipse compilan (banco, misiones, jurassic, hotel) + propiedades. Commits: `5c0ebc8` (diagrama), `a6eb9d9` (día-prueba), + este lote.

## 2026-06-19 — Auditoría de consistencia (QA, no contenido nuevo)

- Detectado defecto: docs P2 escritos ANTES de leer exámenes reales (`plantilla-prueba2`, `chuleta-mental`, `mock-prueba2`, `mock-prueba2-rpg`) decían `split(";")` y "arreglos fijos" → **contradecían** `examen-real-analisis.md` (coma, `List`, I/O en App). Riesgo: confundir al alumno el finde.
- Fix: banner "⚠️ AJUSTE EXAMEN REAL" en plantilla y chuleta + aclarada la regla colección (arreglo fijo P1 / `List` P2) + notas en los 2 mocks P2. Los docs de P1 quedan intactos (P1 sí usa arreglos fijos — correcto).
- Verificación: **9/9 soluciones de mocks coinciden exacto con su golden `esperado.txt`**; **5/5 sistemas en paquetes compilan**; **0 referencias rotas** (Ejercicios .java, carpetas eclipse_*, docs .md cruzados).
- Sin contenido nuevo: solo consistencia/QA. El kit ya estaba saturado.

## 2026-06-19 — OBJETIVO REAL: Examen Recuperativo (Estacionamiento UCN)

- El alumno confirmó que su próxima prueba es el **Recuperativo/Recalificación** (`Material Pruebas Pasadas/Recas`), NO la Prueba 2 estándar. Leí el PDF real (8-jul-2024, "Gestión de Estacionamiento UCN", 1000 pts).
- Resuelto completo y verificado: `ejercicios/Nivel9_Integracion/eclipse_estacionamiento/` (14 .java). Reproduce el formato del ejemplo del PDF: NORMAL 486/42/3588, ALTERNATIVA 0/0/3000. Datos reconstruidos desde el ejemplo (limpios; los del PDF son del .txt oculto de Campus Virtual).
- Mecánicas nuevas (no estaban en P1/P2): **SistemaFactory de 2 variantes** (Normal/Alternativo vía Template Method `minutosEfectivos`), **join de 2 archivos + acumular** (patente), **unicidad por dueño** (`Set<String> ruts` → omitir), **filtros dentro del Visitor**, fórmula condicional de camión, patente más larga con empates.
- Trampa detectada: "patente con más letras" — el ejemplo oficial empareja por **largo total** (7=7), no letras alfabéticas. Flag para el día de la prueba.
- Prep: `aprendizaje/examen-recuperativo.md` (formato, 4 mecánicas nuevas, plan, checklist). Banners/READMEs reorientados a este objetivo. Memoria: `examen-recuperativo-target`.
- Commit: `1e47339`.
