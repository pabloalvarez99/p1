/*
 * Nivel 7 — Ejercicio 59: IRepositorio + RepositorioImpl
 *
 * ENUNCIADO:
 *   Contrato IRepositorio (agregar, eliminar, contiene, total) sobre arreglo
 *   fijo. agregar rechaza duplicados y lleno. eliminar usa swap-remove. La
 *   busqueda se extrae a indiceDe() -> sin loop anidado. main usa la interfaz.
 *
 * SALIDA ESPERADA:
 *   agregar Ana: true
 *   agregar Beto: true
 *   agregar Ana (dup): false
 *   contiene Beto: true
 *   eliminar Ana: true
 *   eliminar Zoe: false
 *   total: 1
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio59_IRepositorio_Impl.java && java Ejercicio59_IRepositorio_Impl
 */
public class Ejercicio59_IRepositorio_Impl {
    public static void main(String[] args) {
        IRepositorio repo = new RepositorioImpl();
        System.out.println("agregar Ana: " + repo.agregar("Ana"));
        System.out.println("agregar Beto: " + repo.agregar("Beto"));
        System.out.println("agregar Ana (dup): " + repo.agregar("Ana"));
        System.out.println("contiene Beto: " + repo.contiene("Beto"));
        System.out.println("eliminar Ana: " + repo.eliminar("Ana"));
        System.out.println("eliminar Zoe: " + repo.eliminar("Zoe"));
        System.out.println("total: " + repo.total());
    }
}

interface IRepositorio {
    boolean agregar(String x);
    boolean eliminar(String x);
    boolean contiene(String x);
    int total();
}

class RepositorioImpl implements IRepositorio {
    private String[] datos = new String[100];
    private int n = 0;

    @Override
    public boolean agregar(String x) {
        if (contiene(x)) return false;          // sin duplicados
        if (n >= datos.length) return false;    // capacidad
        datos[n] = x;
        n++;
        return true;
    }

    @Override
    public boolean eliminar(String x) {
        int idx = indiceDe(x);
        if (idx < 0) return false;
        datos[idx] = datos[n - 1];              // swap-remove
        datos[n - 1] = null;
        n--;
        return true;
    }

    @Override
    public boolean contiene(String x) {
        return indiceDe(x) >= 0;
    }

    private int indiceDe(String x) {            // metodo extraido -> sin loop anidado
        for (int i = 0; i < n; i++) {
            if (datos[i].equals(x)) return i;
        }
        return -1;
    }

    @Override
    public int total() {
        return n;
    }
}
