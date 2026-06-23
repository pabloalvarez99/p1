# Agregar un tipo nuevo (lo que el recuperativo pide) + el costo del Visitor

> El enunciado del recuperativo exige: "su código debe ser escrito pensando en el futuro... debe ser fácil agregar un nuevo tipo". Esto muestra EXACTAMENTE qué tocar para sumar un 4º tipo a `eclipse_estacionamiento` (un `Bus`), y por qué el Visitor cobra un peaje. **Verificado: compila.**

## Caso: agregar `Bus` a Estacionamiento UCN

### 1. Nuevo tipo (1 archivo nuevo) — `dominio/Bus.java`
```java
package dominio;
import logica.VisitorVehiculo;
public class Bus extends Vehiculo {
    private int pasajeros;
    public Bus(String rut, String nombre, String patente, String modelo, int pasajeros) {
        super(rut, nombre, patente, modelo); this.pasajeros = pasajeros;
    }
    public int getPasajeros() { return pasajeros; }
    @Override public String tipo() { return "BUS"; }
    @Override public void aceptar(VisitorVehiculo v) { v.visitar(this); }
}
```

### 2. Factory (+1 línea) — `dominio/VehiculoFactory.java`  ← BARATO (Open/Closed)
```java
case "bus"    -> new Bus(rut, nombre, patente, modelo, Integer.parseInt(extra));
```
El Factory crece sin romper nada: esa es la parte "fácil de extender".

### 3. Interface Visitor — `logica/VisitorVehiculo.java`  ← el peaje empieza aquí
```java
import dominio.Bus;          // ⚠️ GOTCHA: si olvidas el import, NO compila.
...
void visitar(Bus b);
```

### 4. TODOS los visitors concretos — el costo real del patrón
Cada clase que implementa `VisitorVehiculo` DEBE agregar su `visitar(Bus)`:
```java
// GananciaVisitor
@Override public void visitar(Bus b) { total += 20.0 * b.getPasajeros() * b.getMinutos() / 5.0; }
// PatenteLargaVisitor
@Override public void visitar(Bus b) { considerar(b.getPatente()); }
```
Si tuvieras 5 visitors, tocas los 5. **Eso es el trade-off del Visitor.**

## ⚠️ Gotcha real (lo verifiqué compilando)

Si agregas `void visitar(Bus b);` a la interface pero **olvidas `import dominio.Bus;`**, el compilador no resuelve `Bus` y escupe una cascada confusa:
```
cannot find symbol: class Bus
name clash: ... two methods with the same erasure  (x varios)
```
No es un problema de diseño — es el **import faltante**. `logica` debe importar la clase concreta de `dominio`. Apenas agregas el import, compila. Si ves "same erasure" tras añadir un tipo al Visitor → revisa el import primero.

## La teoría que esto demuestra (cae en prueba)

- **Visitor: barato agregar una OPERACIÓN** (un visitor nuevo, no tocas las clases) / **caro agregar un TIPO** (tocas la interface + todos los visitors).
- **Factory: al revés** — agregar un tipo es 1 línea.
- Por eso el enunciado combina ambos: Factory hace fácil el tipo nuevo en la CREACIÓN; el Visitor te cobra en las OPERACIONES. Saber esto = puntos en la pregunta de diseño/justificación.

## Checklist "agregué un tipo"

- [ ] Clase nueva extiende la base + `tipo()` + `aceptar(v) { v.visitar(this); }`.
- [ ] Factory: 1 `case` nuevo.
- [ ] Interface Visitor: `import` de la clase + `visitar(NuevoTipo)`.
- [ ] CADA visitor concreto: su `visitar(NuevoTipo)`.
- [ ] (si aplica) datos de ejemplo con el tipo nuevo.
- [ ] Compila + corre.

> Mismo procedimiento aplica a `eclipse_bodegas`, `eclipse_jurassic`, etc. Practícalo: agrega un tipo a uno y haz que compile.
