# Guía de Diagrama de Clases (vale 15-20%, se entrega EN PAPEL)

> El examen pide el diagrama de clases (a veces + modelo de dominio) en papel. Se califica la **visibilidad** y las **relaciones**. Penaliza "todo público" y "gets/sets para todo". Esta guía: notación + receta + 2 diagramas reales resueltos (Jurassic, Hotel).

## 1. Notación mínima (lo que el corrector busca)

**Caja de clase** (3 zonas):
```
┌───────────────────────┐
│      NombreClase       │   <- «abstract» o «interface» arriba si aplica
├───────────────────────┤
│ - atributo : Tipo      │   <- atributos (casi siempre privados '-')
├───────────────────────┤
│ + metodo() : Tipo      │   <- metodos
└───────────────────────┘
```

**Visibilidad** (¡esto se califica!):
- `-` privado (atributos: casi SIEMPRE).
- `+` público (solo métodos que otros usan: `aceptar`, `visitar`, `especie`, los del contrato).
- `#` protegido (campos de la clase base que usan las hijas).
- **No pongas todo `+`. No pongas getters/setters para todo** — solo los que el Visitor/sistema realmente usan.

**Relaciones** (flechas — dibújalas bien):
| Relación | Símbolo | Cuándo |
|---|---|---|
| Herencia (`extends`) | línea sólida + triángulo hueco ▷ a la base | `Tiranosaurio ──▷ Dinosaurio` |
| Realización (`implements`) | línea **punteada** + triángulo hueco ▷ a la interfaz | `EstadisticasVisitor ┄┄▷ VisitorDinosaurio` |
| Composición/agregación (tiene-un, guarda) | línea + rombo ◆ en el contenedor | `Sistema ◆── Dinosaurio` (lista) |
| Dependencia (usa, parámetro) | flecha **punteada** ┄┄> | `Dinosaurio ┄┄> VisitorDinosaurio` (lo recibe `aceptar`) |

## 2. Receta (de enunciado/código a diagrama)

1. **Una caja por clase/interfaz.** Marca `«abstract»` / `«interface»`.
2. Llena atributos (`-`) y solo los métodos relevantes (`+`).
3. **Herencia**: subtipos ──▷ base.
4. **Realización**: cada impl ┄┄▷ su interfaz (`*Visitor` ┄┄▷ `Visitor...`; `SistemaImpl` ┄┄▷ `ISistema`).
5. **El Sistema guarda la colección**: `Sistema ◆── Elemento`.
6. **Visitor double dispatch** (las 2 dependencias que delatan el patrón):
   - `Elemento ┄┄> Visitor` (porque `aceptar(Visitor)`).
   - `Visitor ┄┄> CadaConcreto` (porque `visitar(Concreto)`).
7. **Factory** ┄┄> los concretos que crea.

## 3. Diagrama RESUELTO — Jurassic (Visitor)  → `ejercicios/Nivel9_Integracion/eclipse_jurassic`

```
        «interface»                         «interface»
        ISistema                            VisitorDinosaurio
        + agregar(Dinosaurio)               + visitar(Tiranosaurio)
        + aplicar(VisitorDinosaurio)        + visitar(Triceratops)
            ▲                               + visitar(Velociraptor)
            ┊ (implements)                  + visitar(Brachiosaurus)
            ┊                                   ▲          ▲
        SistemaImpl                             ┊          ┊ (implements)
        - dinosaurios : List<Dinosaurio> ◆──┐   ┊          ┊
        + agregar(...)                      │  EstadisticasVisitor   AdaptacionVisitor
        + aplicar(...)                      │  - norte/sur : int[]   - mejor : Dinosaurio
                                            │  - masPesado...        - mejorValor : double
                                            │  + getNorte()...       + getMejor()...
                                            │
                  ┌─────────────────────────┘ (guarda la lista)
                  ▼
        «abstract» Dinosaurio  ┄┄> VisitorDinosaurio   (aceptar recibe el visitor)
        # id : int
        # peso, altura, velocidad : double
        # region : String
        + getId(), getPeso(), getAltura(), getVelocidad(), getRegion()
        + especie() : String        {abstract}
        + aceptar(VisitorDinosaurio) {abstract}
                  ▲   ▲   ▲   ▲   (herencia)
       ┌──────────┘   │   │   └────────────┐
   Tiranosaurio   Triceratops  Velociraptor   Brachiosaurus
   - cicatrices    - planta     - distancia    - largoCuello
   + getCicatrices + getPlanta  + getDistancia + getLargoCuello
   + especie()     + especie()  + especie()    + especie()
   + aceptar()     + aceptar()  + aceptar()    + aceptar()

   DinosaurioFactory ┄┄> Tiranosaurio, Triceratops, Velociraptor, Brachiosaurus  (crea)
   App ┄┄> ISistema, DinosaurioFactory, EstadisticasVisitor, AdaptacionVisitor
```
La firma del Visitor (`VisitorDinosaurio ┄┄> cada concreto`) + `Dinosaurio ┄┄> VisitorDinosaurio` son la **huella del patrón Visitor**. Dibújalas.

## 4. Diagrama RESUELTO — Hotel (Singleton + Factory)  → `eclipse_hotel`

```
        SistemaHotel  «Singleton»
        - instancia : SistemaHotel {static}
        - habitaciones : List<Habitacion> ◆──────┐
        - espera : List<Pasajero> ◆──────────┐    │
        - precioPorPersona : int             │    │
        - SistemaHotel()  (ctor privado)     │    │
        + getInstance() : SistemaHotel {static}    │
        + agregar Habitacion / alojar(Pasajero)    │
        + getGanancia() : int                 │    │
                                              │    │
        «abstract» Pasajero  <───────────────┘    │ (guarda)
        # nombre : String                          │
        + categoria() {abstract}                   ▼
        + puedeAlojarse(Habitacion) {abstract}   «abstract» Habitacion
        + alojarEn(Habitacion) {abstract}        # capacidad : int
            ▲        ▲ (herencia)                # ocupantes : List<Pasajero> ◆── Pasajero
        Premium    Normal                        # exclusiva : boolean
        + categoria()  + categoria()             + estaVacia(), tieneEspacio()
        + puedeAlojarse + puedeAlojarse          + agregar(Pasajero), hacerExclusiva()
        + alojarEn      + alojarEn               + etiqueta() {abstract}
                                                     ▲        ▲ (herencia)
        PasajeroFactory ┄┄> Premium, Normal      Simple    Compartida
        HabitacionFactory ┄┄> Simple, Compartida           - (capacidad)
        App ┄┄> SistemaHotel, PasajeroFactory, HabitacionFactory
```
Marcas del patrón: `SistemaHotel` con `- instancia {static}` + ctor privado = **Singleton**. Las dos `*Factory ┄┄>` concretos = **Factory**.

## 5. Errores que bajan nota

- Poner **todo `+`** (público). Atributos van `-` (o `#` si la hija los usa).
- Getters/setters para CADA atributo. Solo los usados.
- Olvidar el `«abstract»`/`«interface»`.
- Confundir herencia (línea sólida ▷) con realización (línea **punteada** ▷).
- No dibujar que el **Sistema contiene la lista** (rombo ◆).
- No mostrar las dependencias del **Visitor** (es lo que prueba que aplicaste el patrón).
- Inventar relaciones que no existen en el código.

## 6. Practica

Por cada sistema de `ejercicios/Nivel9_Integracion/eclipse_*`, dibuja su diagrama EN PAPEL sin mirar, luego compáralo con el código. En la prueba: primero el diagrama (te ordena la cabeza), después tipeas.
