/*
 * Nivel 7 — Ejercicio 49: Interfaz ISistema + SistemaImpl (programar contra la interfaz)
 *
 * ENUNCIADO:
 *   Define un contrato ISistema (agregar, total, reporte) y una implementacion
 *   SistemaImpl sobre arreglo fijo. El main usa SOLO el tipo interfaz.
 *   Rechazar nombres duplicados. Sin loops anidados (extraer 'existe').
 *
 * SALIDA ESPERADA:
 *   Total: 2
 *   Miembros:
 *    - Ana
 *    - Beto
 *
 * EN LA PRUEBA REAL (split por capas):
 *   logica/ISistema.java       -> interface ISistema
 *   dominio/SistemaImpl.java    -> class SistemaImpl implements ISistema
 *   logica/App.java            -> main
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio49_ISistema_Impl.java && java Ejercicio49_ISistema_Impl
 */
public class Ejercicio49_ISistema_Impl {
    public static void main(String[] args) {
        ISistema sistema = new SistemaImpl();   // programar contra la interfaz, no la impl
        sistema.agregar("Ana");
        sistema.agregar("Beto");
        sistema.agregar("Ana");                 // duplicado -> rechazado
        System.out.println("Total: " + sistema.total());
        System.out.println(sistema.reporte());
    }
}

interface ISistema {
    void agregar(String nombre);
    int total();
    String reporte();
}

class SistemaImpl implements ISistema {
    private String[] nombres = new String[100];
    private int n = 0;

    @Override
    public void agregar(String nombre) {
        if (existe(nombre)) return;             // validacion: sin duplicados
        if (n >= nombres.length) return;        // validacion: capacidad
        nombres[n] = nombre;
        n++;
    }

    private boolean existe(String nombre) {     // metodo extraido -> sin loop anidado
        for (int i = 0; i < n; i++) {
            if (nombres[i].equals(nombre)) return true;
        }
        return false;
    }

    @Override
    public int total() {
        return n;
    }

    @Override
    public String reporte() {
        String r = "Miembros:";
        for (int i = 0; i < n; i++) {
            r += "\n - " + nombres[i];
        }
        return r;
    }
}
