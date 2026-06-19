/*
 * Nivel 0 — Demo 4: Herencia + abstract + override
 *
 * CONCEPTO: una clase abstracta define lo común y deja "huecos" (métodos
 *   abstractos) que cada subclase rellena. describir() es un método PLANTILLA:
 *   código compartido que llama al hueco sonido(). El padre no sabe (ni
 *   pregunta) qué subclase es.
 *
 * SALIDA ESPERADA:
 *   Toby hace Guau
 *   Michi hace Miau
 *
 * COMPILAR/CORRER:
 *   javac Demo4_Herencia.java && java Demo4_Herencia
 */
public class Demo4_Herencia {
    public static void main(String[] args) {
        Animal a1 = new Perro("Toby");    // referencia del tipo padre
        Animal a2 = new Gato("Michi");
        System.out.println(a1.describir());
        System.out.println(a2.describir());
    }
}

abstract class Animal {
    protected String nombre;

    protected Animal(String nombre) {
        this.nombre = nombre;
    }

    public abstract String sonido();              // hueco que rellena cada subclase

    public String describir() {                   // plantilla: usa el hueco
        return nombre + " hace " + sonido();
    }
}

class Perro extends Animal {
    public Perro(String nombre) { super(nombre); }
    @Override public String sonido() { return "Guau"; }
}

class Gato extends Animal {
    public Gato(String nombre) { super(nombre); }
    @Override public String sonido() { return "Miau"; }
}
