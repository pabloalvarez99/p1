# Catálogo de Biblioteca — solución del SIMULACRO 4 (menú CLI)

Solución de referencia de `aprendizaje/simulacro-recuperativo-4/PRUEBA.md`. **MIRA SOLO DESPUÉS de resolverlo en frío.**

Twist nuevo: **menú interactivo** (`while`+`switch` leyendo `System.in`), con guarda `hasNextLine()` para no romper si se acaba stdin.

Molde: 2 Visitors (`CatalogoVisitor` texto por tipo + `ConteoVisitor` conteo+copias), Factory de libros, Sistema, I/O en App, `List`, CSV coma, sin ciclos anidados.

Verificado con entrada `1,2,0`: catálogo correcto, conteo Fisicos 2/Digitales 1/Audiolibros 1, total copias 18.

```bash
cd eclipse_biblioteca2
javac logica/*.java dominio/*.java
java logica.App           # escribe 1/2/0 en la consola
# por pipe:  printf "1\n2\n0\n" | java logica.App
```

> En Eclipse el menú se usa escribiendo en la consola integrada.
