# Examen Recuperativo (SIMULACRO 3) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Simulacro 3, twist nuevo: **escribir el reporte a un archivo** (`BufferedWriter`) además de imprimirlo. Siéntalo EN FRÍO. Datos: `pacientes.txt`, `consultas.txt`. Solución (NO mirar hasta terminar): `../../ejercicios/Nivel9_Integracion/eclipse_veterinaria/`.

## Instrucciones

1. Lea DOS veces. Herencia. **Visitor** para los cálculos. **Factory** para los tipos. **Sistema** + toda la **I/O en la App**. Sin ciclos anidados. **javadoc** en operaciones del Sistema. Diagrama en papel (20%). Export .zip.

---

## Problema. Clínica Veterinaria (1000 puntos)

Una veterinaria gestiona **pacientes** (animales) y cobra por consultas. Tipos: **Perro**, **Gato**, **Exotico**.

Todos tienen: `codigo`, `rut_dueño`, `nombre_dueño`. Extra por tipo:

| Tipo | Extra |
|---|---|
| Perro | peso en kg (entero) |
| Gato | número de vidas (entero) |
| Exotico | número de permiso CITES (entero) |

**Cobro** por paciente:
- **Perro:** `8000 · consultas`; si pesa **≥ 30 kg** (perro grande): `10000 · consultas`.
- **Gato:** `6000 · consultas`.
- **Exotico:** `15000 · consultas` (recargo por manejo especial).

Archivos (CSV coma): `pacientes.txt` (`codigo,rut,nombre,tipo,extra`) y `consultas.txt` (`codigo,n`; si el código se repite, **acumular** las consultas).

## Requerimientos

Construya una app Java que lea ambos archivos y:

1. Vía **Visitor**: el **total** cobrado, el **total cobrado a perros grandes** (≥30 kg), y el **conteo por tipo**.
2. Liste cada paciente: `TIPO: codigo rut nombre consultas`.
3. **Escriba TODO el reporte (puntos 1 y 2) a un archivo `reporte.txt`** usando `BufferedWriter`, además de mostrarlo por pantalla.

## Consideraciones

- **Un dueño = un paciente**: si el `rut` ya tiene paciente, **omita** el nuevo.
- `List`. CSV coma. I/O solo en App. `main` puede `throws IOException`.

## Ejemplo de ejecución (con los `.txt` de esta carpeta)

```
=== Veterinaria ===
TotalGeneral: 83000.0
TotalPerrosGrandes: 10000.0
Conteo -> Perros: 2, Gatos: 1, Exoticos: 1
ListaPacientes:
PERRO: P1 111 ANA 2 consultas
GATO: P2 222 BETO 2 consultas
EXOTICO: P3 333 CATA 3 consultas
PERRO: P4 444 DANI 1 consultas
Reporte escrito en reporte.txt
```
El archivo `reporte.txt` queda con el mismo contenido (sin la última línea). PX se omite (rut 111 duplicado); P2 acumula 1+1=2.

## Lo nuevo (twist)

- **Escribir a archivo** con `BufferedWriter`/`FileWriter` (no olvidar `bw.close()`). Construye el reporte como `String`/`StringBuilder` una sola vez y úsalo para pantalla Y archivo.

## Entregables

- [ ] Diagrama de clases en papel (20%).
- [ ] Código (80%): herencia + Visitor + Factory + Sistema + App con I/O (incluida la escritura).
- [ ] .zip a Campus Virtual.

> Compara con `eclipse_veterinaria/`. El `reporte.txt` está en `.gitignore` (es generado).
