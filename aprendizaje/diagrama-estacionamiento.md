# Diagrama de clases — Examen Recuperativo (Estacionamiento UCN)

> El diagrama vale **20%** y va EN PAPEL. Este es el del sistema resuelto `ejercicios/Nivel9_Integracion/eclipse_estacionamiento/`, derivado del código verificado. Cópialo a mano hasta que te salga solo. Notación: `diagrama-clases-guia.md`.

## Leyenda
`──▷` herencia (extends, línea sólida) · `┄┄▷` realización (implements, punteada) · `◆──` composición (tiene lista) · `┄┄>` dependencia (usa/parámetro/crea) · `-` privado `#` protegido `+` público · `{A}` abstracto `{S}` static

## Jerarquía Vehiculo + Visitor

```
                         «interface» VisitorVehiculo
                         + visitar(Auto)
                         + visitar(Camion)
                         + visitar(Moto)
                              ▲   ▲            ▲ (implements)
              ┌───────────────┘   │            └─────────────┐
   GananciaVisitor          PatenteLargaVisitor        (cualquier visitor futuro)
   - total : double         - maxLargo : int
   - autosMasSeis : double  - patentes : List<String>
   - camionesMenosDos:double + visitar(Auto/Camion/Moto)
   + visitar(Auto/Camion/Moto) + getPatentes() : List
   + getTotal()/...                ▲
        │                          │
        │ (visitar recibe cada concreto) ┄┄> Auto, Camion, Moto
        ▼
   «abstract» Vehiculo  ┄┄> VisitorVehiculo   (aceptar recibe el visitor)
   # rut, nombreDueno, patente, modelo : String
   # minutos : int
   + getRut()/getPatente()/getMinutos()/setMinutos()/addMinutos()
   + tipo() : String              {A}
   + aceptar(VisitorVehiculo)     {A}
   + linea() : String
        ▲          ▲          ▲ (herencia)
   ┌────┘          │          └─────┐
  Auto           Camion            Moto
  - cantAsientos:int  - kilos:double   - cilindrada:int
  + getCantAsientos() + getToneladas() + getCilindrada()
  + tipo()/aceptar()  + tipo()/aceptar() + tipo()/aceptar()

  VehiculoFactory                       (crea los 3 concretos)
  + crear(String[]) : Vehiculo {S}  ┄┄> Auto, Camion, Moto
```

## Arquitectura del Sistema (con Factory de 2 variantes)

```
        «interface» ISistema
        + agregar(Vehiculo)
        + acumularTiempo(String, int)
        + aplicarPolitica()
        + aplicar(VisitorVehiculo)
        + getVehiculos() : List<Vehiculo>
              ▲ (implements)
              ┊
        «abstract» SistemaBase  ◆────────────────> Vehiculo   (List<Vehiculo>)
        - vehiculos : List<Vehiculo>
        - ruts : Set<String>            (un dueño = un vehiculo)
        + agregar() / acumularTiempo() / aplicarPolitica() / aplicar() / getVehiculos()
        - buscarPorPatente(String) : Vehiculo
        # minutosEfectivos(int) : int   {A}   <- lo unico que cambia
              ▲              ▲ (herencia)
        SistemaNormal     SistemaAlternativo
        # minutosEfectivos  # minutosEfectivos
          (= acumulado)       (acumulado>=10 ? acumulado : 0)

        SistemaFactory                       (crea la variante de Sistema)
        + getSistema(int) : ISistema {S}  ┄┄> SistemaNormal, SistemaAlternativo

        App  ┄┄>  SistemaFactory, VehiculoFactory, GananciaVisitor,
                  PatenteLargaVisitor, ISistema     (orquesta + TODA la I/O)
```

## Lo que el corrector busca en ESTE diagrama

- **Visitor** visible: `Vehiculo ┄┄> VisitorVehiculo` (por `aceptar`) **y** `VisitorVehiculo ┄┄> Auto/Camion/Moto` (por `visitar`). Las 2 flechas = huella del patrón.
- **Herencia doble**: la de `Vehiculo` (3 hijos) y la de `SistemaBase` (Normal/Alternativo).
- **Realización**: visitors ┄┄▷ `VisitorVehiculo`; `SistemaBase` ┄┄▷ `ISistema`.
- **Composición**: `SistemaBase ◆── Vehiculo` (guarda la lista).
- **Dos Factory** (`VehiculoFactory`, `SistemaFactory`) con `┄┄>` a lo que crean, métodos `{S}`.
- Visibilidad: atributos `-`/`#`, no todo público, sin gets/sets de relleno.
- `minutosEfectivos` marcado `{A}` en base, implementado en las 2 subclases (Template Method).

## Truco para dibujarlo rápido en la prueba (orden)

1. Caja `Vehiculo` al centro + 3 hijos abajo.
2. `VisitorVehiculo` a un lado + 2 visitors implementándolo; flechas `aceptar`/`visitar`.
3. `ISistema` → `SistemaBase` → Normal/Alternativo; rombo ◆ a `Vehiculo`.
4. Las 2 Factory con flechas a lo que crean.
5. `App` arriba con dependencias a Factory/visitors/ISistema.
6. Revisa visibilidad y que estén las 2 flechas del Visitor.
