# Análisis de la Prueba 2 REAL — lo que de verdad piden

> Basado en los 2 exámenes reales del curso: **22-jun-2024** (New Jurassic World) y **09-dic-2023** (Property Boss + Hotel EIC). Esto MANDA sobre cualquier suposición de las ayudantías.

## Estructura real de la Prueba 2

- **3 horas.** 60% = nota 4.0.
- Suele tener **2 problemas**:
  - **Ruteo / trazado (≈30%)**: te dan código y debes decir qué imprime / dibujar la GUI. Incluye **Singleton + Factory + Swing** (JFrame/JPanel/JButton/BorderLayout/BoxLayout).
  - **Sistema grande (≈70%)**: lees un archivo, modelas con herencia + patrón(es), respondes consultas.
- **Entregables en PAPEL**: Modelo de Dominio (10%) y/o Diagrama de Clases (15-20%). El resto es código.
- Entrega: exportar proyecto como **.zip (Export ▸ Archive File)** a Campus Virtual. JRE **17**.

## Patrones que SÍ caen (evidencia real)

| Patrón | Evidencia | Probabilidad |
|---|---|---|
| **Visitor** | New Jurassic World ("DEBE utilizar Visitor"); Property Boss ("Modele los ingresos con Visitor") | **ALTÍSIMA — casi seguro** |
| **Singleton** | Hotel EIC ("Modele el sistema como un Singleton"); el Sistema suele ser Singleton | ALTA |
| **Factory** | Hotel EIC ("creación de pasajeros y habitaciones como Factory") | ALTA |
| **Strategy** | No apareció en estos 2 exámenes (sí en ayudantía 11) | MEDIA-BAJA |

**Conclusión:** domina **Visitor** sobre todo. Luego Singleton (el Sistema) + Factory (crear tipos). Strategy = repaso ligero.

## ⚠️ Convenciones REALES (corrigen lo que practicaste)

1. **CSV con COMA `,`** — `propiedades.txt`, `fauna.txt` usan coma, NO `;`. → `linea.split(",")`.
   (Ojo: las ayudantías usan `;`. En el EXAMEN ha sido coma. Lee el enunciado y usa lo que diga.)
2. **`ArrayList` / `List` está PERMITIDO** — "los dinosaurios deben estar en **una sola lista**"; el ruteo usa `new ArrayList<>()`. La regla "arreglos fijos" es de **Prueba 1**, no de Prueba 2.
3. **TODA la I/O va en la `App`** — "toda la lectura de datos y salidas a la pantalla se hacen desde la App". El `Sistema` y el dominio **calculan y devuelven datos**, NO imprimen. La `App` hace `Scanner` + `System.out`.
4. **NO getters/setters para todo** — "No se aceptarán gets y sets". Expón solo los métodos necesarios (los que el Visitor realmente usa). En el diagrama justifica visibilidad.
5. **Redondear a la unidad** — montos enteros: `Math.round(x)` o `(long)`. Formato salida `Tipo: $entero`.
6. **Atributos diferenciales opcionales** — una línea trae 1 o 2 campos extra según el tipo → parsear el largo del `split` o por tipo.
7. **Sin ciclos anidados** — igual que siempre: extraer funciones.
8. **Herencia obligatoria** + **"DEBE crear un Sistema"**.

## Las 3 consultas típicas del problema grande (New Jurassic World)

1. **Conteo por categoría** (por hemisferio × especie) → Visitor que acumula contadores.
2. **Máximo por criterio** (más pesado / alto / veloz) → Visitor o recorrido con selección directa (sin sort).
3. **Cálculo polimórfico + max** ("tasa de adaptación", fórmula distinta por especie, gana el mayor) → método abstracto por especie (o Visitor) + selección del máximo.

## Cómo esto cambia tu práctica de fin de semana

- Practica el **Visitor** hasta dormido. Es EL patrón.
- Acostúmbrate a **`List` + `split(",")` + I/O en App** (no en el Impl). Ver solución `eclipse_jurassic/` (hecha al estilo del examen real).
- Practica el **ruteo**: lee `ruteo-guia.md` — trazar Singleton/Factory/Swing y dibujar la GUI.
- Ten lista la **plantilla** con I/O en App: App lee archivo → crea objetos (Factory) → Sistema los guarda en `List` → Visitors calculan → App imprime resultados redondeados.

## Checklist de entrega (Prueba 2 real)

- [ ] Herencia + clase abstracta base.
- [ ] **Visitor** implementado (double dispatch `aceptar`/`visitar`, sin `instanceof`).
- [ ] Clase **Sistema** (a veces Singleton).
- [ ] **Factory** si piden crear varios tipos.
- [ ] **I/O solo en App** (Scanner + println). Dominio/Sistema devuelven datos.
- [ ] `List` para la colección (o lo que pida el enunciado).
- [ ] `split(",")` o lo que indique el formato del archivo.
- [ ] Montos **redondeados a la unidad**.
- [ ] Sin ciclos anidados (funciones extraídas).
- [ ] Sin gets/sets innecesarios.
- [ ] **Diagrama de clases / modelo de dominio en papel.**
- [ ] Exportar **.zip** (Export ▸ Archive File) a Campus Virtual.
