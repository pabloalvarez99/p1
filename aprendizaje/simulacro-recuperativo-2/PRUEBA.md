# Examen Recuperativo (SIMULACRO 2) — Programación Orientada a Objetos

| | |
|---|---|
| Nombre | __________________________ |
| RUT | __________________ |
| Puntaje total | 1000 pts · Aprobación (4.0): 600 pts |
| Duración | 3 horas |

> Simulacro 2, más difícil: **dos jerarquías que se cruzan** + **join de 3 archivos**. Siéntalo EN FRÍO. Datos: `carreras.txt`, `estudiantes.txt`, `inscripciones.txt` (en esta carpeta). Solución (NO mirar hasta terminar): `../../ejercicios/Nivel9_Integracion/eclipse_universidad2/`.

## Instrucciones

1. Lea la prueba completa DOS veces. Use herencia. Patrón **Visitor** para los cálculos. **Factory** para crear los tipos. Arquitectura con **Sistema**; toda la **I/O en la App**. Sin ciclos anidados. **javadoc** en operaciones del Sistema. Diagrama de clases en papel (20%). Export .zip a Campus Virtual.

---

## Problema. Matrícula Universitaria (1000 puntos)

Una universidad gestiona **estudiantes** y **carreras**. Hay 3 tipos de estudiante: **Pregrado**, **Postgrado**, **Intercambio**.

Las **carreras** tienen: `codigo`, `nombre`, `arancel` (entero). Archivo `carreras.txt`:
```
codigo,nombre,arancel
```

Los **estudiantes** tienen: `id`, `rut`, `nombre`, `tipo`, `facultad`. Archivo `estudiantes.txt`:
```
id,rut,nombre,tipo,facultad
```

Las **inscripciones** ligan un estudiante (por `id`) a una carrera (por `codigo`). Un estudiante puede inscribir varias carreras. Archivo `inscripciones.txt`:
```
id_estudiante,codigo_carrera
```

El **pago** de cada estudiante = (suma de aranceles de sus carreras inscritas) × **factor de beca**, según tipo:
- Pregrado: ×1.0 (paga todo)
- Postgrado: ×0.8 (20% beca)
- Intercambio: ×0.5 (50% beca)

## Requerimientos

1. Vía **Visitor**: el **total** a recaudar (con beca) y el **total pagado solo por estudiantes Pregrado**.
2. La(s) **carrera(s) con más estudiantes inscritos** (si hay empate, muéstrelas todas). [conteo cruzado entre las dos jerarquías]
3. Liste cada estudiante: `TIPO: id rut nombre carreras=N pago=...`.

## Consideraciones

- **Un rut = un estudiante**: si se lee otro estudiante con un rut ya registrado, **omítalo** (y sus inscripciones se ignoran).
- Una inscripción a un `id` o `codigo` inexistente se ignora.
- `List` permitido. CSV con **coma**. I/O solo en App.

## Ejemplo de ejecución (con los `.txt` de esta carpeta)

```
TotalConBeca: 20200.0
TotalPregrado: 14000.0
CarrerasMasInscritos: INF(2) IND(2)
ListaEstudiantes:
PREGRADO: E1 111 ANA carreras=1 pago=5000.0
POSTGRADO: E2 222 BETO carreras=1 pago=3200.0
PREGRADO: E3 333 CATA carreras=2 pago=9000.0
INTERCAMBIO: E4 444 DANI carreras=1 pago=3000.0
```
(EX con rut 111 se omite; sus inscripciones se ignoran. E3 inscribe INF e IND → paga 9000.)

## Lo nuevo (vs el examen real Estacionamiento)

- **Dos jerarquías**: una con herencia + Visitor (Estudiante) y otra simple (Carrera); el Sistema las **cruza** en `inscribir`.
- **Join de 3 archivos** + composición (cada estudiante guarda su lista de carreras).
- **Conteo cruzado**: "carrera con más inscritos" recorre carreras contando inscripciones.

## Entregables

- [ ] Diagrama de clases en papel (20%) — incluye AMBAS jerarquías y la relación estudiante◆──carrera.
- [ ] Código (80%): herencia + Visitor + 2 Factory + Sistema + App con I/O.
- [ ] .zip a Campus Virtual.

> Compara con `eclipse_universidad2/`. Si dominas este (dos jerarquías), el examen real (una jerarquía) se siente fácil.
