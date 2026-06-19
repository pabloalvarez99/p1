# Nivel 8 — Patrones de diseño (Prueba 2)

Singleton · Factory · Strategy · Visitor — en el **idioma exacto del curso** (verificado contra `Claptzzz/Ayudantias-POO`):

- Factory: `public static X crear(String tipo, ...)` con `switch` expression + `default -> throw new IllegalArgumentException(...)`.
- Visitor: interfaz con `visitar(ConcretaA)`, `visitar(ConcretaB)`...; elemento `abstract void aceptar(Visitor v)`; cada concreta hace `v.visitar(this)` (**double dispatch**, sin `instanceof`).
- Strategy: interfaz de 1 método + concretas + un `Selector.seleccionar(...)` que devuelve la estrategia.
- Singleton: ctor privado + `static` instancia + `getInstance()`.

> Banco = un archivo por ejercicio (clase pública = nombre). En prueba real: split `dominio`/`logica` (ver cabecera de cada `.java`).

## Resueltos (referencia, compilan + corren)

| Archivo | Patrón | Enseña |
|---|---|---|
| `Ejercicio50_Singleton_Banco.java` | Singleton | instancia única, ctor privado, `getInstance`, estado compartido |
| `Ejercicio51_Factory_Cuentas.java` | Factory | `switch` expr, crear por String, `default throw`, parseo de línea |
| `Ejercicio52_Strategy_Despacho.java` | Strategy | algoritmos intercambiables, `Selector`, inyección de comportamiento |
| `Ejercicio53_Visitor_Cuentas.java` | Visitor | double dispatch, 2 visitors sobre 1 jerarquía, sin `instanceof` |
| `Ejercicio54_Singleton_Logger.java` | Singleton | estado compartido entre métodos |
| `Ejercicio55_Factory_Figuras.java` | Factory | área polimórfica, redondeo locale-independiente |
| `Ejercicio56_Strategy_Orden.java` | Strategy | criterio de orden intercambiable (sort sin loop anidado) |
| `Ejercicio57_Visitor_Figuras.java` | Visitor | suma de área + conteo por tipo |
| `Ejercicio58_Visitor_Empleados.java` | Visitor | nómina + reporte; regla de sueldo en el visitor |
| `Ejercicio64_Singleton_Configuracion.java` | Singleton | clave/valor, update-or-insert |
| `Ejercicio65_Factory_Animales.java` | Factory | sonido polimórfico por tipo |
| `Ejercicio66_Strategy_Envio.java` | Strategy | costo por tipo de envío |
| `Ejercicio67_Visitor_Documentos.java` | Visitor | exportar texto distinto por tipo de documento |
| `Ejercicio69_Strategy_Pago.java` | Strategy | medio de pago intercambiable (recargo tarjeta) |
| `Ejercicio70_Visitor_Expresion.java` | Visitor | árbol de expresión recursivo (evaluar + imprimir) — clásico |
| `Ejercicio71_Factory_Notificacion.java` | Factory | notificación por canal (email/sms/push) |

## Enunciados para construir tú (active recall)

**Singleton**
1. `Configuracion` singleton con pares clave/valor (arreglo fijo).
2. `Logger` singleton que acumula mensajes y los imprime al final.
3. `ContadorGlobal` singleton; demostrar que 3 referencias comparten el conteo.

**Factory**
4. `AnimalFactory.crear(tipo)` → Perro/Gato/Hurón, cada uno con sonido propio.
5. `FiguraFactory.crear(tipo, dims)` → Circulo/Rectangulo/Triangulo, calcular área polimórfica.
6. Leer `cuentas.txt` (`tipo;titular;saldo`) y crear cada cuenta vía factory + `saldoTotal`.

**Strategy**
7. `EstrategiaOrden` (asc/desc/porLargo) aplicada a un arreglo de String.
8. `EstrategiaEnvio` (normal/express/retiro) → costo distinto; selector por string.
9. `EstrategiaPlanificacion` estilo misiones (porRiesgo/porTiempo/porRecursos) + selector con reglas (`if nivel==ALTO`...).

**Visitor**
10. Jerarquía `Figura` + `VisitorArea` y `VisitorPerimetro`.
11. Jerarquía `Empleado` (Gerente/Tecnico/Vendedor) + `VisitorSueldo` + `VisitorReporte`.
12. Misiones (Exploracion/Investigacion/Colonizacion) + `EstadisticasVisitor` (suma por tipo). Combina con #9 (Strategy+Visitor+Factory) = nivel Prueba 2 real.

**Integración (Prueba 2 completa)**
13. Sistema bancario por capas: `CuentaFactory` + `AplicarComisionVisitor` + `SumarSaldosVisitor`, leyendo de archivo, con `ISistema`/`Impl`.

## Compilar / correr

```bash
cd ejercicios/Nivel8_Patrones
javac Ejercicio50_Singleton_Banco.java && java Ejercicio50_Singleton_Banco
javac Ejercicio51_Factory_Cuentas.java && java Ejercicio51_Factory_Cuentas
javac Ejercicio52_Strategy_Despacho.java && java Ejercicio52_Strategy_Despacho
javac Ejercicio53_Visitor_Cuentas.java && java Ejercicio53_Visitor_Cuentas
```
