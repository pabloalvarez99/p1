# Nivel 9 — Integración (Prueba 2 real)

Sistemas completos por capas que **combinan patrones** + lectura de archivo, como la Segunda Prueba real (ref: `Claptzzz/Ayudantias-POO`, Ayudantías 09 y 11).

## Resueltos (referencia, compilan + corren)

| Archivo | Patrones combinados | Lee |
|---|---|---|
| `Ejercicio62_Banco_Factory_Visitor.java` | Factory + Visitor + ISistema/Impl | `data/cuentas.txt` |
| `Ejercicio63_Misiones_Strategy_Visitor.java` | Factory + Strategy + Visitor | `data/misiones.txt` |
| `Ejercicio68_Zoo_Factory_Strategy_Visitor.java` | Factory + Strategy + Visitor | `data/zoo.txt` |
| `Ejercicio72_Plantilla_Minima.java` | Factory + Visitor + ISistema (esqueleto mínimo a memorizar) | `data/items.txt` |
| `Ejercicio73_Universidad_Factory_Visitor.java` | Factory + Visitor + ISistema (reporte con estado + promedio) | `data/alumnos.txt` |
| `Ejercicio74_Tienda_Factory_Strategy_Visitor.java` | Factory + Strategy + Visitor (descuento por categoría) | `data/productos.txt` |
| `Ejercicio75_Inventario_Menu.java` | Factory + Visitor + ISistema + **menú CLI** (while+switch) | `data/inventario.txt` |
| `Ejercicio76_Hospital_Factory_Strategy_Visitor.java` | Factory + Strategy + Visitor (triage, edad promedio) | `data/pacientes.txt` |
| `Ejercicio77_Streaming_Factory_Strategy_Visitor.java` | Factory + Strategy + Visitor (facturación mensual/anual) | `data/suscripciones.txt` |
| `Ejercicio78_Flota_Factory_Visitor.java` | Factory + Visitor (capacidad + consumo promedio) | `data/flota.txt` |
| `Ejercicio79_Torneo_Tabla_Ranking.java` | **tabla/ranking por selección** (sin sort, sin loop anidado) | `data/equipos_liga.txt` |
| `Ejercicio80_Concierto_Factory_Strategy_Visitor.java` | Factory + Strategy + Visitor (aforo + recaudación) | `data/entradas.txt` |
| `Ejercicio81_Cursos_Join_DosArchivos.java` | **join de 2 archivos** + validación de cupo | `data/cursos.txt` + `inscripciones.txt` |
| `Ejercicio82_Banco_Singleton_Factory.java` | **Singleton como sistema** + Factory + polimorfismo | `data/movimientos.txt` |
| `Ejercicio83_RRHH_Sentinel_Opcional.java` | Factory + Visitor + **campo opcional con sentinel `-`** | `data/empleados_rrhh.txt` |
| `Ejercicio84_Ventas_EscribirArchivo.java` | **escribir a archivo** (BufferedWriter) + leer de vuelta | `data/ventas.txt` → `salida.txt` |

Cada uno demuestra:
- **Factory** crea entidades por `tipo` desde cada línea del archivo.
- **Visitor** agrega operaciones (comisión / estadísticas) sin tocar las clases ni `instanceof`.
- **Strategy** (misiones) elige el algoritmo de planificación por reglas (`EstrategiaSelector`).
- **ISistema/Impl** + capas: el `main` orquesta contra contratos, no contra impls.

## Cómo se separa en la prueba real (paquetes)

```
logica/    -> ISistemaBanco, VisitorCuenta, EstrategiaPlanificacion, App(main)
dominio/   -> Cuenta + subtipos, CuentaFactory, *Visitor, Estrategia*, *Selector
data/      -> cuentas.txt, misiones.txt
```
En el banco (este nivel) van en UN archivo para compilar/correr directo.

**Versiones reales en paquetes (para Eclipse) — los DOS moldes de Prueba 2:**
- `eclipse_banco/` — **2 patrones** (Factory + Visitor), separado en `logica/` + `dominio/` + `App`.
- `eclipse_misiones/` — **3 patrones** (Factory + Strategy + Visitor), espejo de la Ayudantía 11 real.

Cada uno trae guía paso a paso para recrearlo en Eclipse de cero (su `README.md`), compila/corre y da la salida exacta. Cualquier Prueba 2 es una variación de estos dos moldes.

- `eclipse_jurassic/` — **EXAMEN REAL 2024 resuelto** (New Jurassic World): Visitor obligatorio, **I/O solo en App**, `List`, CSV con **coma**. El molde más fiel a la prueba. Ver `../../aprendizaje/examen-real-analisis.md`.
- `eclipse_hotel/` — **EXAMEN REAL 2023 resuelto** (Hotel EIC): **Singleton + Factory** + archivo por bloques + lista de espera. El otro combo que cae (sin Visitor). Salida idéntica al PDF.
- `eclipse_propiedades/` — **EXAMEN REAL 2023 resuelto** (Property Boss): **2 visitors** (ingresos sin/con admin) con fórmulas condicionales por tipo + atributos opcionales + parseo PXX. El Visitor más difícil. Verificado a mano.
- `eclipse_estacionamiento/` — **🎯 EXAMEN RECUPERATIVO resuelto** (Estacionamiento UCN, 2024): Visitor + Factory + **SistemaFactory (2 variantes)** + **join 2 archivos** + **unicidad por dueño**. **Es la próxima prueba del alumno.** Prep: `../../aprendizaje/examen-recuperativo.md`.

## Enunciados para construir tú

1. Agrega un `TopSaldoVisitor` que encuentre el titular con mayor saldo (sin `instanceof`).
2. Agrega tipo `CuentaPremium` (Factory + visitar nuevo) — observa qué archivos tocas (costo del Visitor al crecer la jerarquía).
3. Misiones: agrega `EstrategiaPorTiempo` real con cálculo y un `ReporteMisionVisitor`.
4. Banco: persiste el reporte a `salida.txt` con `BufferedWriter`.
5. Sistema de torneo: `EquipoFactory` + `EstadisticasVisitor` + tabla por selección directa (combina con Nivel6).

## Compilar / correr

```bash
cd ejercicios/Nivel9_Integracion
javac Ejercicio62_Banco_Factory_Visitor.java && java Ejercicio62_Banco_Factory_Visitor
javac Ejercicio63_Misiones_Strategy_Visitor.java && java Ejercicio63_Misiones_Strategy_Visitor
# o con ruta explícita:  java Ejercicio62_Banco_Factory_Visitor data/cuentas.txt
```
