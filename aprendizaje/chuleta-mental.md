# Chuleta mental — lo que llevas EN LA CABEZA a la prueba

> No es para copiar (es mental). Son los 7 fragmentos que debes poder escribir sin pensar. Relee esto el lunes antes de entrar.
>
> ⚠️ **AJUSTE EXAMEN REAL** (ver `examen-real-analisis.md`): en la **Prueba 2** el separador del CSV suele ser **coma `,`** (no `;`), **`List` está permitido** (no te obligues a arreglo fijo) y **la I/O va en `App`**. Los fragmentos de abajo usan `;` por costumbre de ayudantía — usa lo que diga el enunciado.

## 1. Factory (switch expression)
```java
static X crear(String tipo, ...) {
    return switch (tipo.toLowerCase()) {
        case "a" -> new A(...);
        default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
    };
}
```

## 2. Visitor (double dispatch)
```java
interface V { void visitar(A a); void visitar(B b); }
abstract class X { abstract void aceptar(V v); }
class A extends X { void aceptar(V v) { v.visitar(this); } }   // this fija el overload
class OpVisitor implements V { public void visitar(A a){...} public void visitar(B b){...} }
```
> **Por qué Visitor y no `instanceof`:** agrega operaciones sin tocar las clases. Caro: agregar un TIPO nuevo (toca todos los visitors).

## 3. Strategy + Selector
```java
interface E { ret metodo(args); }
class EA implements E { public ret metodo(args){...} }
class Selector { static E seleccionar(x){ if(cond) return new EA(); return new pordefecto(); } }
```

## 4. Singleton
```java
class S {
    private static S instancia;
    private S() {}
    static S getInstance(){ if(instancia==null) instancia=new S(); return instancia; }
}
```

## 5. Leer archivo
```java
Scanner sc = new Scanner(new File(ruta));
while (sc.hasNextLine()) {
    String l = sc.nextLine().trim();
    if (l.isEmpty()) continue;
    String[] p = l.split(";");
    // crear con p[0], p[1], ...
}
sc.close();
```

## 6. Programar contra la interfaz
```java
ISistema s = new SistemaImpl();   // tipo = interfaz, no la impl
```

## 7. Recorrer aplicando un visitor (sin loop anidado)
```java
private void aplicar(V v) { for (int i=0;i<n;i++) elementos[i].aceptar(v); }
```

---

## Reglas que cuestan puntos si las olvidas
`private` · **sin loops anidados** (extrae `existe`/`buscar`/`aplicar`) · **sin `instanceof` en el padre** · `toString()` en modelos · validar al insertar · Factory `default -> throw` · `default` en switch expression (obligatorio). · Colección: **arreglo fijo en P1, `List` OK en P2**. · **I/O solo en `App`** (P2).

## Si te trabas
Escribe primero la **interface ISistema** (copia las operaciones del enunciado). Luego el `abstract` + subtipos. El resto es la plantilla. No empieces por el `main`.

## Respira
Tienes el esqueleto memorizado. El enunciado solo cambia los nombres del dominio. Identifica los patrones, escribe el esqueleto, rellena. Revisa el checklist. Entrega.
