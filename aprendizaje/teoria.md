# Banco de teoría — Q&A para recall (secciones conceptuales de prueba)

> Tapa la respuesta, recupera en voz alta (Feynman), destapa, compara. Las pruebas tienen preguntas de teoría: estas son las frecuentes.

## OOP fundamentos

**Q1. ¿Qué es encapsulación y por qué `private` + getters?**
A: Ocultar el estado tras la clase; el exterior solo lo cambia por métodos que validan → el objeto nunca queda inválido y puedes cambiar la implementación sin romper a los clientes.

**Q2. ¿Diferencia entre clase y objeto?**
A: La clase es el molde (define atributos/métodos); el objeto es una instancia concreta con su propio estado.

**Q3. ¿Qué hace `static`?**
A: Pertenece a la clase, no a la instancia: un único valor/método compartido por todas. Se accede por la clase (`Producto.getTotal()`).

**Q4. ¿`this` para qué sirve?**
A: Referencia al objeto actual; desambigua atributo vs parámetro (`this.nombre = nombre`).

## Herencia / polimorfismo

**Q5. `abstract class` vs `interface`. ¿Cuándo cada una?**
A: `abstract` = clase parcial con estado + métodos compartidos, herencia ÚNICA (relación "es-un" con código común). `interface` = contrato puro (sin estado), implementación MÚLTIPLE ("puede-hacer"). Si necesitas compartir campos/código → abstract; si solo el contrato y múltiples capacidades → interface.

**Q6. ¿Qué es polimorfismo?**
A: Una referencia del tipo padre ejecuta el método de la subclase real en runtime (dynamic dispatch). Permite tratar objetos heterogéneos de forma uniforme.

**Q7. ¿Por qué evitar `instanceof` + cast en el padre/cliente?**
A: Acopla el cliente a cada subtipo; al agregar un tipo hay que tocar todos los `if`. Mejor: método polimórfico (cada subclase "sabe" su regla) o Visitor.

**Q8. ¿Sobrecarga (overload) vs sobreescritura (override)?**
A: Overload = mismo nombre, distinta firma, se resuelve en COMPILACIÓN por tipo estático. Override = misma firma en subclase, se resuelve en RUNTIME por tipo real.

## SOLID (lo mínimo que preguntan)

**Q9. Single Responsibility.** A: una clase, una razón para cambiar.
**Q10. Open/Closed.** A: abierto a extensión, cerrado a modificación → agregar comportamiento sin editar lo existente (Strategy, Visitor lo facilitan).
**Q11. Liskov.** A: una subclase debe poder reemplazar al padre sin romper expectativas.
**Q12. Interface Segregation.** A: muchas interfaces específicas mejor que una gigante.
**Q13. Dependency Inversion.** A: depende de abstracciones (interfaces), no de concretas → "programar contra la interfaz".

## Patrones

**Q14. ¿Qué problema resuelve Singleton y cómo se garantiza?**
A: Una sola instancia + acceso global. Constructor `private` (nadie hace `new`) + atributo `static` + `getInstance()` con init perezoso.

**Q15. ¿Qué resuelve Factory? ¿Qué devuelve?**
A: Centraliza la creación por tipo (string/enum) para que el cliente no haga `new` de concretas. Devuelve la abstracción (clase base/interfaz).

**Q16. ¿Qué resuelve Strategy?**
A: Algoritmos intercambiables tras una interfaz; se elige/inyecta en runtime sin `if`/`switch` gigante en el cliente.

**Q17. ¿Qué resuelve Visitor?**
A: Agregar operaciones NUEVAS a una jerarquía estable sin modificar sus clases ni usar `instanceof`.

**Q18. Explica double dispatch.**
A: La operación ejecutada depende de DOS tipos. `elemento.aceptar(visitor)` (1º: tipo del elemento) → dentro hace `visitor.visitar(this)` (2º: `this` con tipo concreto elige el overload correcto).

**Q19. Trade-off de Visitor: ¿qué es barato y qué caro?**
A: Barato: agregar una OPERACIÓN nueva (= un visitor nuevo, no tocas las clases). Caro: agregar un TIPO nuevo (debes añadir `visitar(NuevoTipo)` a TODOS los visitors). Factory/jerarquía normal es al revés.

**Q20. Factory vs Strategy: ¿en qué se parecen y diferencian?**
A: Factory CREA objetos; Strategy elige COMPORTAMIENTO. Un `Selector` que devuelve la estrategia correcta es, en esencia, un factory de algoritmos.

**Q21. ¿Por qué "programar contra la interfaz"?**
A: Declarar variables/parámetros del tipo interfaz (`ISistema s = new SistemaImpl()`) desacopla: puedes cambiar la implementación sin tocar al cliente; facilita testear y extender.

## Arquitectura del curso

**Q22. ¿Qué va en `logica/` y qué en `dominio/`?**
A: `logica` = contratos/interfaces (`ISistema`, `VisitorX`, `EstrategiaX`) + `App` (entrada). `dominio` = modelo + implementaciones concretas (clases, `*Factory`, `*Visitor`, estrategias).

**Q23. ¿Por qué `ISistema` + `SistemaImpl` en vez de solo una clase?**
A: El contrato (`ISistema`) define QUÉ; la impl define CÓMO. El `App` depende del contrato → se puede sustituir la impl sin cambiar el `main` (Dependency Inversion).

## Auto-test

Si puedes responder Q5, Q7, Q14–Q21 sin titubear y en <30 s cada una → tienes la teoría de prueba a nivel top 1%.
