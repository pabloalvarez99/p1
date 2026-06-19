/*
 * Nivel 8 — Ejercicio 64: Singleton (Configuracion clave/valor)
 *
 * ENUNCIADO:
 *   Configuracion unica accesible globalmente. set(clave,valor) (actualiza si ya
 *   existe), get(clave) (null si no existe). Arreglo fijo, busqueda extraida.
 *
 * SALIDA ESPERADA:
 *   idioma=es
 *   tema=oscuro
 *   falta=null
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio64_Singleton_Configuracion.java && java Ejercicio64_Singleton_Configuracion
 */
public class Ejercicio64_Singleton_Configuracion {
    public static void main(String[] args) {
        Configuracion.getInstance().set("idioma", "es");
        Configuracion.getInstance().set("tema", "oscuro");
        leer();
    }

    private static void leer() {   // lee via la misma instancia global
        System.out.println("idioma=" + Configuracion.getInstance().get("idioma"));
        System.out.println("tema=" + Configuracion.getInstance().get("tema"));
        System.out.println("falta=" + Configuracion.getInstance().get("noexiste"));
    }
}

class Configuracion {
    private static Configuracion instancia;
    private String[] claves = new String[50];
    private String[] valores = new String[50];
    private int n = 0;

    private Configuracion() { }

    public static Configuracion getInstance() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public void set(String clave, String valor) {
        int i = indice(clave);
        if (i >= 0) { valores[i] = valor; return; }   // actualiza
        if (n >= claves.length) return;
        claves[n] = clave;
        valores[n] = valor;
        n++;
    }

    public String get(String clave) {
        int i = indice(clave);
        return i >= 0 ? valores[i] : null;
    }

    private int indice(String clave) {
        for (int i = 0; i < n; i++) {
            if (claves[i].equals(clave)) return i;
        }
        return -1;
    }
}
