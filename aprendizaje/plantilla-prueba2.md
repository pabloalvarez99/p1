# Plantilla Prueba 2 — el esqueleto que memorizas

> El 80% de una Prueba 2 es ESTE esqueleto. Memorízalo hasta escribirlo en blanco en ~10 min. Luego solo rellenas el dominio del enunciado.
> Versión runnable mínima: `ejercicios/Nivel9_Integracion/Ejercicio72_Plantilla_Minima.java` (compila/corre).
>
> ⚠️ **AJUSTE EXAMEN REAL** (ver `examen-real-analisis.md` + moldes `eclipse_jurassic`/`eclipse_hotel`): en la **Prueba 2** real usa **`List` + `split(",")` + I/O en `App`** (esta plantilla muestra estilo ayudantía con arreglo fijo y `;`). Sustituye `private X[] elementos = new X[100]` por `private List<X> elementos = new ArrayList<>()` y `split(";")` por el separador del enunciado (suele ser coma).

## Mapa mental (qué va dónde)

```
logica/   = CONTRATOS      -> interface ISistema, interface VisitorX, interface EstrategiaX, App(main)
dominio/  = MODELO + IMPL  -> abstract X + subtipos, XFactory, *Visitor, Estrategia*, *Selector, SistemaImpl
data/     = el .txt
```
En banco/un-archivo todo junto; en la prueba real, separa en paquetes si lo piden.

## Esqueleto (rellena los <huecos>)

```java
// ---------- CONTRATOS (logica) ----------
interface ISistema {
    void agregar(X x);
    <tipoRet> <operacion>();        // p.ej. double total()
    String reporte();
}

interface VisitorX {                 // una firma por subtipo concreto
    void visitar(ConcA a);
    void visitar(ConcB b);
}

interface EstrategiaX {              // si piden Strategy
    <tipoRet> <metodo>(<args>);
}

// ---------- MODELO (dominio) ----------
abstract class X {
    protected <campos>;
    protected X(<args>) { /* this.x = x; */ }
    public abstract void aceptar(VisitorX v);     // Visitor: 1er dispatch
    @Override public String toString() { return <...>; }
}

class ConcA extends X {
    public ConcA(<args>) { super(<...>); }
    @Override public void aceptar(VisitorX v) { v.visitar(this); }   // 2do dispatch
}
// ... ConcB igual

// ---------- FACTORY ----------
class XFactory {
    public static X crear(String tipo, <args>) {
        return switch (tipo.toLowerCase()) {
            case "a" -> new ConcA(<...>);
            case "b" -> new ConcB(<...>);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

// ---------- VISITOR concreto (una operacion) ----------
class OpVisitor implements VisitorX {
    private <acumulador>;
    @Override public void visitar(ConcA a) { /* opera */ }
    @Override public void visitar(ConcB b) { /* opera */ }
    public <tipo> get<Resultado>() { return <acumulador>; }
}

// ---------- STRATEGY (si aplica) ----------
class EstrConc implements EstrategiaX { @Override public <ret> <metodo>(<args>) { return <...>; } }
class SelectorX {
    public static EstrategiaX seleccionar(<args>) {
        if (<cond>) return new EstrConc();
        /* ... */ return new <porDefecto>();
    }
}

// ---------- SISTEMA (impl del contrato) ----------
class SistemaImpl implements ISistema {
    private X[] elementos = new X[100];
    private int n = 0;
    @Override public void agregar(X x) { if (n < elementos.length) { elementos[n] = x; n++; } }
    private void aplicar(VisitorX v) { for (int i = 0; i < n; i++) elementos[i].aceptar(v); }  // recorrido extraido
    @Override public <ret> <operacion>() { OpVisitor v = new OpVisitor(); aplicar(v); return v.getResultado(); }
    @Override public String reporte() {
        String r = "=== <titulo> ===\n";
        for (int i = 0; i < n; i++) r += elementos[i] + "\n";
        return r;
    }
}
```

## Lectura de archivo (memoriza este bloque)

```java
import java.io.File; import java.io.FileNotFoundException; import java.util.Scanner;

static void cargar(ISistema s, String ruta) throws FileNotFoundException {
    Scanner sc = new Scanner(new File(ruta));
    while (sc.hasNextLine()) {
        String linea = sc.nextLine().trim();
        if (linea.isEmpty()) continue;
        String[] p = linea.split(";");
        s.agregar(XFactory.crear(p[0], /* p[1], Integer.parseInt(p[2]), ... */));
    }
    sc.close();
}
```

## main (orquesta contra la interfaz)

```java
public static void main(String[] args) throws FileNotFoundException {
    ISistema s = new SistemaImpl();          // contra la INTERFAZ
    cargar(s, "data/<archivo>.txt");
    // s.aplicarAlgo();  // si hay visitor de mutacion (p.ej. comision)
    System.out.print(s.reporte());
    System.out.println("<label>: " + s.<operacion>());
}
```

## Orden de escritura en la prueba (rápido y sin trabarte)

1. `interface ISistema` (qué pide el enunciado).
2. `abstract X` + subtipos (con `aceptar` si hay Visitor).
3. `XFactory` (switch).
4. `VisitorX` + visitor(s) concreto(s).
5. `EstrategiaX` + `Selector` (si aplica).
6. `SistemaImpl`.
7. `cargar` + `main`.
8. Compila mentalmente → corre con los datos del enunciado → checklist reglas.
