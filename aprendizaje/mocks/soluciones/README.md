# Soluciones de referencia — ⚠️ MIRA SOLO DESPUÉS DE INTENTAR

Una solución por mock, en su propia carpeta (clases aisladas → `javac` sin choques). Compilan y corren (JDK 21); su salida coincide **exacto** con la "salida esperada" del mock.

> **Regla:** primero siéntate el mock en frío (90 min). Recién después compara. Mirar antes = perder el active recall (lo que de verdad sube la nota).

| Carpeta | Mock | Patrones / twist | Correr (desde `soluciones/`) |
|---|---|---|---|
| `parking/` | parking | Factory + Visitor | `javac parking/SolParking.java && java -cp parking SolParking parking/tickets.txt` |
| `gimnasio/` | gimnasio | Factory + Strategy + Visitor | `javac gimnasio/SolGimnasio.java && java -cp gimnasio SolGimnasio gimnasio/membresias.txt` |
| `aerolinea/` | aerolínea | Factory + Strategy + Visitor | `javac aerolinea/SolAerolinea.java && java -cp aerolinea SolAerolinea aerolinea/vuelos.txt` |
| `restaurante/` | restaurante | Factory + Strategy + Visitor | `javac restaurante/SolRestaurante.java && java -cp restaurante SolRestaurante restaurante/pedido.txt` |
| `biblioteca/` | mock-prueba2 | Factory + Strategy + Visitor | `javac biblioteca/SolBiblioteca.java && java -cp biblioteca SolBiblioteca biblioteca/recursos.txt` |
| `rpg/` | rpg | Factory + Strategy + Visitor | `javac rpg/SolEscuadron.java && java -cp rpg SolEscuadron rpg/escuadron.txt` |
| `banco/` | banco-b | Visitor + twist no-participa | `javac banco/SolBanco.java && java -cp banco SolBanco banco/cuentas2.txt` |
| `hotel/` | hotel | Factory + Visitor + twist overlap | `javac hotel/SolHotel.java && java -cp hotel SolHotel hotel/reservas.txt` |
| `refugio/` | mock-prueba1 (P1) | herencia/composición/menú | `printf "1\n2\n3\nperro\n0\n" \| (cd refugio && javac SolRefugio.java && java SolRefugio animales.txt)` |

Cada carpeta trae su `.java` + su `.txt` de datos.
