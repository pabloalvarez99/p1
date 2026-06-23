# Banco en paquetes — estructura Eclipse / curso real

Misma lógica que `../Ejercicio62_Banco_Factory_Visitor.java`, pero **separada en paquetes `logica` y `dominio`**, tal como lo arma el curso y como lo recreas tú en Eclipse. Este es el "molde" estructural de una Prueba 2.

## Estructura

```
eclipse_banco/
  logica/      ISistemaBanco (interface) · VisitorCuenta (interface) · App (main)
  dominio/     Cuenta + CuentaAhorro/Corriente/Empresarial · CuentaFactory ·
               AplicarComisionVisitor · SumarSaldoVisitor · SistemaBancoImpl
  cuentas.txt  (va en la RAÍZ del proyecto, no dentro de src)
```

Regla del curso: `logica` = contratos + `App`; `dominio` = implementaciones. Los paquetes se importan entre sí (es normal).

## Cómo recrearlo en Eclipse (Java / Oracle) — de cero

1. **File ▸ New ▸ Java Project**. Nombre: `Banco`. JRE **17+** (se usa `switch` expression).
2. Sobre `src`: **New ▸ Package** → `logica`. Otra vez → `dominio`.
3. En cada paquete: **New ▸ Class** y pega el contenido (la clase pública = nombre del archivo).
4. Pon **`cuentas.txt` en la raíz del proyecto** (al nivel de `src`, NO dentro). `App` lo lee con ruta relativa.
5. `App.java` (paquete `logica`) tiene el `main`. **Run As ▸ Java Application**.
6. Compara la consola con la **salida esperada** (abajo).

> En Eclipse no necesitas argumentos: `App` usa `"cuentas.txt"` por defecto (raíz del proyecto).
> Si sale `FileNotFoundException`: el `.txt` quedó dentro de `src` o con otro nombre. Muévelo a la raíz.

## Salida esperada

```
=== Cuentas ===
Ahorro | Ana | $900.0
Corriente | Beto | $1700.0
Empresarial | ACME | $3500.0
Ahorro | Dora | $1400.0
Saldo total: $7500.0
```

## Compilar por terminal (opcional, si no usas Eclipse)

```bash
cd eclipse_banco
javac logica/*.java dominio/*.java
java logica.App
```

## Para practicar de cero

Cierra estos archivos. En un proyecto Eclipse nuevo, **reconstruye los 11 `.java` sin mirar** siguiendo el orden de `../../../aprendizaje/plantilla-prueba2.md` (interface → abstract+subtipos → Factory → Visitor → Impl → App). Corre y compara con la salida esperada. Esa es la práctica que aprueba.
