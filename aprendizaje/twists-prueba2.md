# Twists Prueba 2 — las variaciones que te van a poner (y cómo resolverlas)

> El esqueleto base (`plantilla-prueba2.md`) es el 80%. Estas son las vueltas de tuerca donde se pierden puntos. Cada una se resuelve con un cambio pequeño y localizado.

## 1. Un tipo NO participa / se comporta distinto
Ej: "las cuentas bloqueadas no pagan comisión", "los reptiles no se alimentan".
→ En el **visitor**, ese `visitar(Tipo)` simplemente **no hace nada** (o hace lo distinto). Nada de `if` por tipo en el cliente: el overload ya separa el caso.
```java
public void visitar(CuentaBloqueada c) { /* no aplica comision */ }
```

## 2. Filtro / condición (solo los que cumplen X)
Ej: "suma solo los mayores de edad", "cuenta solo aprobados".
→ `if` **dentro** del `visitar` o del acumulador:
```java
public void visitar(Alumno a) { if (a.getNota() >= 4.0) aprobados++; }
```

## 3. Máximo / Top-N (sin ordenar)
Ej: "el de mayor saldo", "los 3 más caros".
→ Visitor (o método) que guarda el mejor por **selección directa**, sin `sort`, sin loop anidado:
```java
public void visitar(Cuenta c){ if (mejor==null || c.getSaldo()>mejor.getSaldo()) mejor=c; }
```
Para Top-N: arreglo de N + insertar-si-supera (método extraído).

## 4. Validación al insertar
Ej: capacidad máxima, sin duplicados, rango sin solape (overlap).
→ En `agregar` del `SistemaImpl`, **antes** de guardar:
```java
public void agregar(X x){ if (existe(x) || n>=arr.length) return; arr[n++]=x; }
```
Overlap: método `seSolapa(inicio,fin)` que recorre y compara rangos (extraído).

## 5. Dos o tres archivos (join)
Ej: autores + libros + préstamos.
→ Carga cada archivo a su arreglo. Cruza por id con un método `buscarPorId(id)` (extraído, sin loop anidado). Mira `Nivel4/Ejercicio42` y `Nivel9` join.

## 6. Strategy elegida por reglas compuestas
Ej: "si nivel ALTO → riesgo; si presupuesto>50000 → recursos; si no → tiempo".
→ `Selector.seleccionar(...)` con `if` encadenados (no en el cliente). Idéntico a `EstrategiaSelector` de `Ejercicio63`.

## 7. Visitor que MUTA vs Visitor que LEE
- Muta (cambia estado): `AplicarComisionVisitor` → `c.setSaldo(...)`.
- Lee (acumula): `SumarSaldoVisitor` → `total += ...`.
→ Puedes pasar **dos visitors** sobre el mismo arreglo (primero mutar, luego leer). Ver `Ejercicio62`.

## 8. Acumular stats y reportar tabla
Ej: "tabla de posiciones del torneo".
→ Visitor acumulador por entidad + `reporte()` que recorre. Orden por selección directa si piden ranking.

## 9. Singleton como Sistema
Ej: "debe existir un único sistema/registro".
→ `SistemaImpl` con ctor privado + `getInstance()`. Combina Singleton + ISistema.

## 10. Menú CLI encima
Ej: opciones 1..n + 0 salir.
→ `while (correr && sc.hasNextLine()) { switch(op){...} }`. **Guarda `hasNextLine`** (evita `NoSuchElementException`). Ver `Ejercicio75`.

## 11. Campos opcionales / sentinel
Ej: campo `-` significa "sin dato".
→ Al parsear: `if (p[i].equals("-")) ...`. Ver `Nivel4/Ejercicio40`.

## 12. Escribir a archivo (salida)
Ej: "guarda el reporte en salida.txt".
→ `BufferedWriter bw = new BufferedWriter(new FileWriter(ruta)); bw.write(...); bw.close();` (envuelve en try o `throws IOException`).

---

## Cómo usar esto el finde
Por cada twist: localiza en cuál de los 7 sistemas de `Nivel9` encaja, modifícalo para incluir el twist, compila/corre. Si puedes meter cualquiera de estos 12 en el esqueleto sin pensar → estás a prueba de curvas el lunes.
