/*
 * Nivel 8 — Ejercicio 65: Factory (animales con sonido polimorfico)
 *
 * ENUNCIADO:
 *   AnimalFactory.crear(tipo) -> Perro/Gato/Huron. Cada uno "sabe" su sonido.
 *   Recorrer e imprimir "Nombre dice Sonido".
 *
 * SALIDA ESPERADA:
 *   Perro dice Guau
 *   Gato dice Miau
 *   Huron dice Tok-tok
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio65_Factory_Animales.java && java Ejercicio65_Factory_Animales
 */
public class Ejercicio65_Factory_Animales {
    public static void main(String[] args) {
        String[] tipos = { "perro", "gato", "huron" };
        Animal[] animales = new Animal[tipos.length];
        int n = 0;
        for (String t : tipos) {
            animales[n] = AnimalFactory.crear(t);
            n++;
        }
        for (Animal a : animales) {
            System.out.println(a.nombre() + " dice " + a.sonido());
        }
    }
}

class AnimalFactory {
    public static Animal crear(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "perro" -> new Perro();
            case "gato"  -> new Gato();
            case "huron" -> new Huron();
            default -> throw new IllegalArgumentException("Animal no valido: " + tipo);
        };
    }
}

abstract class Animal {
    public abstract String nombre();
    public abstract String sonido();
}

class Perro extends Animal {
    @Override public String nombre() { return "Perro"; }
    @Override public String sonido() { return "Guau"; }
}

class Gato extends Animal {
    @Override public String nombre() { return "Gato"; }
    @Override public String sonido() { return "Miau"; }
}

class Huron extends Animal {
    @Override public String nombre() { return "Huron"; }
    @Override public String sonido() { return "Tok-tok"; }
}
