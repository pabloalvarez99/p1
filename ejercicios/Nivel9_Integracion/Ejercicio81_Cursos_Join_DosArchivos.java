/*
 * Nivel 9 — Ejercicio 81: Cursos + inscripciones (TWIST: join de 2 archivos)
 *
 * ENUNCIADO:
 *   Leer data/cursos.txt ("codigo;nombre;cupo") y data/inscripciones.txt
 *   ("codigoCurso;alumno"). Cada inscripción referencia un curso por código:
 *   hay que BUSCARLO (join) y validar el cupo. Reportar cada curso con sus
 *   inscritos. Búsqueda extraída -> sin loop anidado.
 *
 * SALIDA ESPERADA:
 *   Inscripcion rechazada (cupo lleno): POO - Cata
 *   === Cursos ===
 *   POO Programacion OO [2/2]
 *    - Ana
 *    - Beto
 *   BD Bases de Datos [1/3]
 *    - Dani
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio81_Cursos_Join_DosArchivos.java && java Ejercicio81_Cursos_Join_DosArchivos
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio81_Cursos_Join_DosArchivos {
    public static void main(String[] args) throws FileNotFoundException {
        String rutaCursos = args.length > 0 ? args[0] : "data/cursos.txt";
        String rutaInsc = args.length > 1 ? args[1] : "data/inscripciones.txt";
        ISistemaCursos sistema = new SistemaCursosImpl();
        cargarCursos(sistema, rutaCursos);
        cargarInscripciones(sistema, rutaInsc);     // join contra los cursos ya cargados
        System.out.print(sistema.reporte());
    }

    private static void cargarCursos(ISistemaCursos s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.agregarCurso(new Curso(p[0], p[1], Integer.parseInt(p[2])));
        }
        sc.close();
    }

    private static void cargarInscripciones(ISistemaCursos s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.inscribir(p[0], p[1]);
        }
        sc.close();
    }
}

interface ISistemaCursos {
    void agregarCurso(Curso c);
    void inscribir(String codigo, String alumno);
    String reporte();
}

class Curso {
    private String codigo;
    private String nombre;
    private int cupo;
    private String[] inscritos;
    private int k = 0;

    public Curso(String codigo, String nombre, int cupo) {
        this.codigo = codigo; this.nombre = nombre; this.cupo = cupo;
        this.inscritos = new String[cupo];
    }

    public String getCodigo() { return codigo; }

    public boolean inscribir(String alumno) {
        if (k >= cupo) return false;
        inscritos[k] = alumno;
        k++;
        return true;
    }

    public String reporte() {
        String r = codigo + " " + nombre + " [" + k + "/" + cupo + "]\n";
        for (int i = 0; i < k; i++) r += " - " + inscritos[i] + "\n";
        return r;
    }
}

class SistemaCursosImpl implements ISistemaCursos {
    private Curso[] cursos = new Curso[100];
    private int n = 0;

    @Override public void agregarCurso(Curso c) {
        if (n < cursos.length) { cursos[n] = c; n++; }
    }

    @Override public void inscribir(String codigo, String alumno) {
        Curso c = buscar(codigo);                 // join
        if (c == null) return;
        if (!c.inscribir(alumno)) {
            System.out.println("Inscripcion rechazada (cupo lleno): " + codigo + " - " + alumno);
        }
    }

    private Curso buscar(String codigo) {         // método extraído -> sin loop anidado
        for (int i = 0; i < n; i++) {
            if (cursos[i].getCodigo().equals(codigo)) return cursos[i];
        }
        return null;
    }

    @Override public String reporte() {
        String r = "=== Cursos ===\n";
        for (int i = 0; i < n; i++) r += cursos[i].reporte();
        return r;
    }
}
