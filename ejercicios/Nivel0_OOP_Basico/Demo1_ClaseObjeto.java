/*
 * Nivel 0 — Demo 1: Clase y objeto
 *
 * CONCEPTO: una clase es un molde; un objeto es una instancia del molde.
 *   - atributos private (estado), constructor (cómo nace), métodos (qué hace),
 *     toString (cómo se imprime).
 *
 * SALIDA ESPERADA:
 *   Ana (20)
 *   Beto (25)
 *   Tras cumpleanos: Ana (21)
 *
 * COMPILAR/CORRER:
 *   javac Demo1_ClaseObjeto.java && java Demo1_ClaseObjeto
 */
public class Demo1_ClaseObjeto {
    public static void main(String[] args) {
        Persona p1 = new Persona("Ana", 20);    // crear objeto (instancia)
        Persona p2 = new Persona("Beto", 25);
        System.out.println(p1);                  // usa toString()
        System.out.println(p2);
        p1.cumplirAnios();                       // el objeto cambia su estado
        System.out.println("Tras cumpleanos: " + p1);
    }
}

class Persona {
    private String nombre;   // estado encapsulado
    private int edad;

    public Persona(String nombre, int edad) {   // constructor
        this.nombre = nombre;
        this.edad = edad;
    }

    public void cumplirAnios() {
        edad++;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + ")";
    }
}
