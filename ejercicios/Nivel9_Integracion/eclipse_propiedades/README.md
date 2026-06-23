# Property Boss — EXAMEN REAL 2023 resuelto (Visitor con fórmulas condicionales)

Solución del **Problema 1 de la Prueba 2 del 09-dic-2023**. El Visitor más difícil: **dos visitors** (ingresos sin/con administración) sobre la misma jerarquía, con **fórmulas condicionales por tipo** y **atributos diferenciales opcionales**.

- **Visitor** (lo exige): `IngresoSinAdminVisitor` y `IngresoConAdminVisitor`, cada uno acumula comisión por tipo.
- **Herencia**: `BienRaiz` + 5 subtipos.
- **Factory**: `BienRaizFactory` con atributos diferenciales **opcionales** (1 o 2 según tipo).
- **I/O solo en App**, CSV con **coma**, montos **redondeados a la unidad**.
- Truco de parseo: depto `PXX` → `piso = numeroDepto / 100` (505 → piso 5).

## Fórmulas (en los visitors)

`comisión = arriendoMensual × %comisión`. `arriendoMensual = avalúo × tasaAnual / 12 (+ extras/condiciones)`.

| Tipo | Arriendo mensual | %com sin | %com con | tasa con-admin |
|---|---|---|---|---|
| Casa Independiente | avalúo·6%/12 + 3·aseo | 50% | 15% | 5.5% |
| Casa en Condominio | avalúo·5%/12 + gastos comunes | 60% | 15% | 4.8% |
| Casa Uso Comercial | avalúo·2%/12 (×1.30 si Alcoholes) | 70% | 20% | = |
| Departamento | avalúo·3.5%/12 (×1.20 si piso≥5) | 30% | 10% | = |
| Espacio Comercial | avalúo·3%/12 (×1.25 si Profesional/Comercial) | 80% | 20% | = |

## Estructura

```
eclipse_propiedades/
  logica/    App (I/O) · ISistema · VisitorBienRaiz
  dominio/   BienRaiz + 5 subtipos · BienRaizFactory ·
             IngresoSinAdminVisitor · IngresoConAdminVisitor · SistemaImpl
  propiedades.txt
```

## propiedades.txt (CSV coma, atributos opcionales)

```
Tipo,Calle,Numero,Comuna,Avaluo,Attr1,[Attr2]
CasaIndependiente,...,avaluo,aseo
CasaCondominio,...,avaluo,letra,gastosComunes
CasaUsoComercial,...,avaluo,tipoPatente
Departamento,...,avaluo,numeroDepto(PXX),letraTorre
EspacioComercial,...,avaluo,numeroLocal,tipoPatente
```

## Salida esperada (con el propiedades.txt de ejemplo)

> Nota: los montos del PDF son para el `propiedades.txt` oculto de Campus Virtual. Estos son para los datos de ejemplo de aquí (verificados a mano). Lo que importa es que las **fórmulas** son correctas.

```
Ingresos sin Administracion
  Casa Independiente: $375000
  Casa en Condominio: $548000
  Casa de Uso Comercial: $136500
  Departamento: $84000
  Espacio Comercial: $375000
Ingresos con Administracion
  Casa Independiente: $105000
  Casa en Condominio: $132000
  Casa de Uso Comercial: $39000
  Departamento: $28000
  Espacio Comercial: $93750
```

## Recrear en Eclipse / terminal

```bash
cd eclipse_propiedades
javac logica/*.java dominio/*.java
java logica.App
```

> Tercer examen real resuelto. Con `eclipse_jurassic` (Visitor simple) y `eclipse_hotel` (Singleton+Factory), cubre los 3 problemas reales que tengo. Análisis: `../../../aprendizaje/examen-real-analisis.md`.
