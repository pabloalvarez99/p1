# Mock Prueba 2 (E) — Banco con interés (TWIST: tipo que no participa)

> 90 min, en frío. Practica el twist #1 de `twists-prueba2.md`: un tipo NO participa en la operación.

## Enunciado

- `abstract Cuenta` con `titular`, `saldo` (private), `getSaldo`/`setSaldo`, `aceptar(VisitorCuenta)`, `toString()`.
  Subtipos: `Ahorro`, `Corriente`, `Bloqueada`.
- **Factory**: `CuentaFactory.crear(tipo, titular, saldo)`.
- **Visitor**: `AplicarInteresVisitor` — Ahorro +5% (`×1.05`), Corriente +2% (`×1.02`), **Bloqueada NO recibe interés** (`visitar(Bloqueada)` no hace nada). Luego `SumaVisitor` para el saldo total.
- **Capa**: `ISistemaBanco` + `SistemaBancoImpl`.
- Lectura: `data/cuentas2.txt`, formato `tipo;titular;saldo`.

## Datos `data/cuentas2.txt`

```
ahorro;Ana;1000
corriente;Beto;2000
bloqueada;Cata;5000
ahorro;Dani;3000
```

## Salida esperada (tras aplicar interés)

```
=== Cuentas ===
Ahorro Ana $1050.0
Corriente Beto $2040.0
Bloqueada Cata $5000.0
Ahorro Dani $3150.0
Saldo total: $11240.0
```

## El punto del ejercicio (twist)

La cuenta bloqueada NO cambia. **No uses `if (x instanceof Bloqueada)`**: simplemente `visitar(Bloqueada b) { }` vacío. El overload del Visitor separa el caso por ti. Esa es la elegancia del patrón y lo que evalúan.

## Rúbrica (100 pts)

| Criterio | Pts |
|---|---|
| `Cuenta` abstracta + 3 subtipos + `aceptar` (double dispatch) | 15 |
| `CuentaFactory` (switch + default throw) | 15 |
| `AplicarInteresVisitor` con Bloqueada vacío (sin `instanceof`) | 30 |
| `SumaVisitor` + `ISistemaBanco`/Impl | 25 |
| Lectura archivo + reglas curso | 15 |

> Referencia de estructura: `Nivel9/Ejercicio62` (mismo patrón, comisión en vez de interés). ≥90 = top 1%.
