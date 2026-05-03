package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 01: CLASE PERSONA
 * ============================================
 *
 * OBJETIVO: Primer contacto con clases. Atributos privados, constructor, getters/setters, toString.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Persona con atributos PRIVADOS:
 *    - rut (String)
 *    - nombre (String)
 *    - edad (int)
 *
 * 2. Implementar:
 *    - Constructor con todos los parámetros
 *    - Getters para los 3 atributos
 *    - Setter solo para nombre y edad (rut NO cambia)
 *    - Método esMayorEdad(): retorna true si edad >= 18
 *    - toString(): formato "rut - nombre (edad)"
 *
 * 3. En el main:
 *    - Crear 3 personas
 *    - Imprimir cada una
 *    - Cambiar nombre de la primera
 *    - Imprimir si es mayor de edad
 *
 * SALIDA ESPERADA:
 * 11.111.111-1 - Pedro (25)
 * 22.222.222-2 - Lucia (16)
 * 33.333.333-3 - Mario (40)
 * Pedro renombrado a Pedro Mod
 * Pedro Mod mayor edad? true
 * Lucia mayor edad? false
 */

public class Ejercicio01_Persona {

    public static void main(String[] args) {
        // TODO: crear 3 personas
        // TODO: imprimir cada una
        // TODO: cambiar nombre primera
        // TODO: imprimir mayoría de edad
    }
}

// TODO: Crear clase Persona aquí debajo
class Persona {
    // TODO: atributos privados
    private String rut;
    private String nombre;
    private int edad;
    // TODO: constructor
    public Persona(String rut, String nombre, int edad){
        this.rut = rut;
        this. nombre = nombre;
        this.edad = edad;
    }
    // TODO: getters
    public String getRut(){return rut;}
    public String getNombre(){return nombre;}
    public int getEdad(){return edad;}
    // TODO: setters (solo nombre y edad)
    public setNombre(String nombre){this.nombre=nombre;}
    public setEdad(String edad){this.edad=edad;}
    // TODO: esMayorEdad()
    public boolean esMayorEdad() {
        if (edad>=18) {
            return true;
        }
        return false;
    }
    // TODO: toString()
    public String toString()
}
