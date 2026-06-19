# Guía rápida de patrones — idioma del curso

> Para Feynman + recall. Tapa la columna derecha y reconstruye. Verificado contra `Claptzzz/Ayudantias-POO`.

## Tabla de decisión (enunciado → patrón)

| Señal en el enunciado | Patrón |
|---|---|
| "una sola instancia", "acceso global", "configuración/registro único" | **Singleton** |
| "crear según un tipo/string", "leer archivo y construir el objeto correcto" | **Factory** |
| "distintas formas de calcular X", "elegir comportamiento", "intercambiable" | **Strategy** |
| "aplicar una operación a toda la jerarquía", "sin modificar las clases", "recorrer tipos heterogéneos y hacer algo distinto por tipo" | **Visitor** |

---

## Singleton

- **Intención:** garantizar UNA instancia + punto de acceso global.
- **Estructura:**
  ```
  class X {
    private static X instancia;   // la unica
    private X() {}                // nadie mas instancia
    static X getInstance(){ if(instancia==null) instancia=new X(); return instancia; }
  }
  ```
- **Olor que elimina:** pasar el mismo objeto por todos lados / estado global disperso.
- **Trampa de prueba:** olvidar el **ctor privado** (deja que hagan `new`) → ya no es singleton.
- **Feynman:** "Un solo objeto compartido; el ctor privado cierra la puerta, `getInstance` es la única llave."

## Factory

- **Intención:** centralizar la creación por tipo; el cliente recibe la abstracción, no hace `new` de la concreta.
- **Idioma del curso:**
  ```java
  public static Cuenta crear(String tipo, ...) {
    return switch (tipo.toLowerCase()) {
      case "ahorro" -> new CuentaAhorro(...);
      case "corriente" -> new CuentaCorriente(...);
      default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
    };
  }
  ```
- **Olor que elimina:** `if/else` de `new` repartidos por todo el código.
- **Trampa:** retornar la concreta en vez de la abstracción/interfaz; olvidar `default -> throw`.
- **Feynman:** "Una fábrica: le dices el tipo (string), te devuelve el objeto ya armado."

## Strategy

- **Intención:** algoritmos intercambiables tras una interfaz; elegir en runtime.
- **Estructura:** interfaz 1-método + N concretas + (a menudo) un `Selector.seleccionar(...)`.
  ```java
  interface EstrategiaX { T aplicar(...); }      // contrato
  class EstrategiaA implements EstrategiaX {...}  // algoritmo 1
  class Selector { static EstrategiaX seleccionar(...){ /* reglas */ } }
  ```
- **Olor que elimina:** un método gigante con `switch`/`if` sobre "modo" que crece sin fin.
- **Trampa:** meter la decisión dentro del cliente en vez de delegar al selector/estrategia.
- **Feynman:** "Mismo hueco, distinta pieza: el comportamiento se enchufa; el cliente no sabe cuál."

## Visitor (el difícil — double dispatch)

- **Intención:** agregar operaciones NUEVAS a una jerarquía estable SIN tocar sus clases.
- **Idioma del curso:**
  ```java
  interface VisitorCuenta { void visitar(CuentaAhorro c); void visitar(CuentaCorriente c); ... }
  abstract class Cuenta { abstract void aceptar(VisitorCuenta v); }
  class CuentaAhorro extends Cuenta { void aceptar(VisitorCuenta v){ v.visitar(this); } }  // this fija el overload
  class ComisionVisitor implements VisitorCuenta { /* una operacion por tipo */ }
  ```
- **Double dispatch:** `c.aceptar(v)` (1° por tipo de cuenta) → `v.visitar(this)` (2° por tipo, elige overload).
- **Olor que elimina:** `if (x instanceof A) ... else if (x instanceof B)` en el padre/cliente.
- **Trampa:** poner `instanceof` "para simplificar" — rompe el patrón. Cada concreta DEBE hacer `v.visitar(this)`.
- **Costo:** agregar un TIPO nuevo obliga a tocar TODOS los visitors (al revés que agregar una operación, que es gratis). Saberlo = punto de teoría.
- **Feynman:** "El objeto se 'deja visitar' y le pasa su tipo real al visitante; así el visitante hace lo correcto sin preguntar de qué tipo es."

---

## Combinaciones típicas en Prueba 2 (ver `Nivel9_Integracion`)

- **Factory + Visitor:** leer archivo → Factory crea cada entidad → Visitor recorre y opera (banco, Ejercicio62).
- **Factory + Strategy + Visitor:** crear entidades → Strategy planifica cada una → Visitor saca estadísticas (misiones, Ejercicio63).
- Todo bajo capas `logica` (contratos) / `dominio` (impls) + `ISistema`/`Impl`.
