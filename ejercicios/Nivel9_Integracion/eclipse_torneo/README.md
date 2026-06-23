# Torneo eSports — solución del SIMULACRO 6 (COMBINADO, el más difícil)

Solución de referencia de `aprendizaje/simulacro-recuperativo-6/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío.**

Combina **4 twists** en un problema:
1. **SistemaFactory** (Normal / Clasificatorio, Template Method `partidasEfectivas`).
2. **Menú CLI** (`while`+`switch` sobre System.in, guarda `hasNextLine`).
3. **Visitor que muta** (`PremioVisitor` guarda el premio en cada jugador) + filtro FPS + bonus precisión.
4. **Ranking** por premio desc (selección directa, sin sort, sin ciclo anidado).

Molde recuperativo: Factory de jugadores, join `jugadores.txt`+`partidas.txt` con acumulación, unicidad por rut, I/O en App, `List`, CSV coma.

Verificado con entrada `1,2,0`: NORMAL total 10900/fps 7500, CLASIFICATORIO 10300 (J4→0), ranking J3>J2>J1>J4 en ambos.

```bash
cd eclipse_torneo
javac logica/*.java dominio/*.java
java logica.App          # escribe 1/2/0 en consola
# por pipe: printf "1\n2\n0\n" | java logica.App
```
