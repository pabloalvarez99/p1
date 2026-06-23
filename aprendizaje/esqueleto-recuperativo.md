# Esqueleto memorizable — Recuperativo (las firmas, sin cuerpos)

> Objetivo: poder escribir ESTE esqueleto de memoria en <15 min. Son las 14 clases del molde (Estacionamiento) con firmas y cuerpos en blanco. Practica: tápalo, reescríbelo, compara. Cuerpos resueltos en `ejercicios/Nivel9_Integracion/eclipse_estacionamiento`. Convenciones reales: `List`, `split(",")`, I/O en App.

## Orden de tipeo + paquetes

```
logica/    VisitorVehiculo · ISistema · App
dominio/   Vehiculo · Auto · Camion · Moto · VehiculoFactory ·
           GananciaVisitor · PatenteLargaVisitor ·
           SistemaBase · SistemaNormal · SistemaAlternativo · SistemaFactory
```

## logica/ (contratos + main)

```java
// VisitorVehiculo.java
package logica;
import dominio.Auto; import dominio.Camion; import dominio.Moto;
public interface VisitorVehiculo {
    void visitar(Auto a);
    void visitar(Camion c);
    void visitar(Moto m);
}

// ISistema.java
package logica;
import dominio.Vehiculo; import java.util.List;
public interface ISistema {
    void agregar(Vehiculo v);
    void acumularTiempo(String patente, int minutos);
    void aplicarPolitica();
    void aplicar(VisitorVehiculo v);
    List<Vehiculo> getVehiculos();
}

// App.java  (TODA la I/O: Scanner + println; lee 2 archivos; corre tipos 0 y 1)
package logica;
// imports dominio.* + java.io/util
public class App {
    public static void main(String[] args) throws FileNotFoundException { /* procesar(0,"NORMAL"); procesar(1,"ALTERNATIVA") */ }
    private static void procesar(int tipo, String titulo) { /* factory -> cargar 2 archivos -> aplicarPolitica -> 2 visitors -> imprimir */ }
    private static void cargarVehiculos(ISistema s, String ruta) { /* split(",") -> VehiculoFactory.crear */ }
    private static void cargarTiempos(ISistema s, String ruta) { /* split(",") -> s.acumularTiempo */ }
}
```

## dominio/ (modelo + impl)

```java
// Vehiculo.java
package dominio; import logica.VisitorVehiculo;
public abstract class Vehiculo {
    protected String rut, nombreDueno, patente, modelo;
    protected int minutos = 0;
    protected Vehiculo(String rut, String nombre, String patente, String modelo) { /* asignar */ }
    public String getRut() {}  public String getPatente() {}
    public int getMinutos() {}  public void setMinutos(int m) {}  public void addMinutos(int m) {}
    public abstract String tipo();
    public abstract void aceptar(VisitorVehiculo v);
    public String linea() { /* "TIPO: patente rut nombre min minutos" */ }
}

// Auto / Camion / Moto  (cada uno: campo extra + getter + tipo() + aceptar(v){ v.visitar(this); })
public class Auto extends Vehiculo {   private int cantAsientos;   /* ctor, getCantAsientos, tipo="AUTO", aceptar */ }
public class Camion extends Vehiculo { private double kilos;       /* getToneladas()=kilos/1000, tipo="CAMION", aceptar */ }
public class Moto extends Vehiculo {   private int cilindrada;     /* getCilindrada, tipo="MOTO", aceptar */ }

// VehiculoFactory.java   (rut,nombre,patente,tipo,modelo,extra)
public class VehiculoFactory {
    public static Vehiculo crear(String[] p) {
        return switch (p[3].toLowerCase()) {
            case "auto" -> /* new Auto(...) */;
            case "camion" -> /* ... */;
            case "moto" -> /* ... */;
            default -> throw new IllegalArgumentException("Tipo no valido: " + p[3]);
        };
    }
}

// GananciaVisitor.java  (total + filtros; formula por tipo)
public class GananciaVisitor implements VisitorVehiculo {
    private double total, autosMasSeis, camionesMenosDos;
    public void visitar(Auto a)   { /* 27*asientos*min/5; if asientos>6 ... */ }
    public void visitar(Camion c) { /* ton=getToneladas(); ton>=2? 30*min*ton/3 : 28*min*ton/4; if ton<2 ... */ }
    public void visitar(Moto m)   { /* total += 10*cilindrada  (sin minutos) */ }
    // getters
}

// PatenteLargaVisitor.java  (max length + empates)
public class PatenteLargaVisitor implements VisitorVehiculo {
    private int maxLargo = -1; private List<String> patentes = new ArrayList<>();
    public void visitar(Auto a){considerar(a.getPatente());} /* + Camion, Moto */
    private void considerar(String p) { /* > limpia y agrega; == agrega */ }
    // getPatentes
}

// SistemaBase.java  (List + Set ruts; Template Method)
public abstract class SistemaBase implements ISistema {
    private List<Vehiculo> vehiculos = new ArrayList<>();
    private Set<String> ruts = new HashSet<>();
    public void agregar(Vehiculo v) { /* si ruts.contains(rut) return; add + ruts.add */ }
    public void acumularTiempo(String pat, int min) { /* buscarPorPatente -> addMinutos */ }
    private Vehiculo buscarPorPatente(String pat) { /* loop -> return / null */ }
    public void aplicarPolitica() { /* setMinutos(minutosEfectivos(getMinutos())) */ }
    protected abstract int minutosEfectivos(int acumulado);
    public void aplicar(VisitorVehiculo v) { /* loop aceptar */ }
    public List<Vehiculo> getVehiculos() { return vehiculos; }
}

// SistemaNormal / SistemaAlternativo  (solo el hook)
class SistemaNormal extends SistemaBase     { protected int minutosEfectivos(int a){ return a; } }
class SistemaAlternativo extends SistemaBase { protected int minutosEfectivos(int a){ return a>=10? a : 0; } }

// SistemaFactory.java
public class SistemaFactory {
    public static ISistema getSistema(int tipo) {
        return switch (tipo) { case 0 -> new SistemaNormal(); case 1 -> new SistemaAlternativo();
                               default -> throw new IllegalArgumentException("..."); };
    }
}
```

## Lo que NO puedes olvidar al rellenar

- `import dominio.X` en `VisitorVehiculo` cuando haya tipos (si no: cascada "same erasure").
- Moto (y Estándar en otros) NO usan minutos.
- Acumular minutos ANTES de `aplicarPolitica`.
- javadoc en las operaciones del Sistema.
- I/O solo en App.

## Práctica de recall (spaced)

Día 1: copia mirando. Día 2: rellena cuerpos con el esqueleto a la vista. Día 3: escribe el esqueleto entero de memoria. Día 4: sistema completo de memoria, compila, compara. Si el día 4 sale en <40 min → listo.
