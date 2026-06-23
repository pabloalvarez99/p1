# Matrícula Universitaria — solución del SIMULACRO 2 (dos jerarquías)

Solución de referencia de `aprendizaje/simulacro-recuperativo-2/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío.**

Lo que lo hace más difícil que el examen real:
- **Dos jerarquías**: `Estudiante` (Pregrado/Postgrado/Intercambio, con Visitor) + `Carrera` (simple). El Sistema las **cruza** en `inscribir(id, codigo)`.
- **Join de 3 archivos**: `carreras.txt` + `estudiantes.txt` + `inscripciones.txt`.
- **Composición**: cada `Estudiante` guarda su `List<Carrera>`.
- **Conteo cruzado**: `carrerasMasInscritos()` recorre carreras por su contador de inscritos (empates incluidos).

Molde recuperativo intacto: Visitor (`PagoVisitor`, pago con beca polimórfica + filtro Pregrado), 2 Factory, Sistema, unicidad por rut, I/O en App, `List`, CSV coma, sin ciclos anidados.

Verificado (salida exacta al enunciado): TotalConBeca 20200, TotalPregrado 14000, empate INF(2)/IND(2).

```bash
cd eclipse_universidad2
javac logica/*.java dominio/*.java
java logica.App
```
