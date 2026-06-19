// Solución de referencia — mock-prueba2 (Biblioteca). Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolBiblioteca {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "recursos.txt";
        ISistemaBiblioteca sistema = new SistemaBibliotecaImpl();
        cargar(sistema, ruta);

        System.out.print(sistema.catalogo());
        System.out.println("Conteo -> " + sistema.conteo());

        int dias = 5;
        System.out.println("Multa estudiante (" + dias + " dias): $" + SelectorMulta.seleccionar("estudiante").calcular(dias));
        System.out.println("Multa docente (" + dias + " dias): $" + SelectorMulta.seleccionar("docente").calcular(dias));
        System.out.println("Multa externo (" + dias + " dias): $" + SelectorMulta.seleccionar("externo").calcular(dias));
    }

    private static void cargar(ISistemaBiblioteca s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.agregar(RecursoFactory.crear(p[0], p[1]));
        }
        sc.close();
    }
}

interface ISistemaBiblioteca {
    void agregar(Recurso r);
    String catalogo();
    String conteo();
}

interface VisitorRecurso {
    void visitar(Libro l);
    void visitar(Revista r);
    void visitar(Audiolibro a);
}

abstract class Recurso {
    protected String titulo;
    protected Recurso(String titulo) { this.titulo = titulo; }
    public String getTitulo() { return titulo; }
    public abstract String tipo();
    public abstract void aceptar(VisitorRecurso v);
}

class Libro extends Recurso {
    public Libro(String t) { super(t); }
    @Override public String tipo() { return "Libro"; }
    @Override public void aceptar(VisitorRecurso v) { v.visitar(this); }
}

class Revista extends Recurso {
    public Revista(String t) { super(t); }
    @Override public String tipo() { return "Revista"; }
    @Override public void aceptar(VisitorRecurso v) { v.visitar(this); }
}

class Audiolibro extends Recurso {
    public Audiolibro(String t) { super(t); }
    @Override public String tipo() { return "Audiolibro"; }
    @Override public void aceptar(VisitorRecurso v) { v.visitar(this); }
}

class RecursoFactory {
    public static Recurso crear(String tipo, String titulo) {
        return switch (tipo.toLowerCase()) {
            case "libro"      -> new Libro(titulo);
            case "revista"    -> new Revista(titulo);
            case "audiolibro" -> new Audiolibro(titulo);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class CatalogoVisitor implements VisitorRecurso {
    private String texto = "";
    @Override public void visitar(Libro l)      { linea("Libro", l.getTitulo()); }
    @Override public void visitar(Revista r)    { linea("Revista", r.getTitulo()); }
    @Override public void visitar(Audiolibro a) { linea("Audiolibro", a.getTitulo()); }
    private void linea(String tipo, String titulo) { texto += "[" + tipo + "] " + titulo + "\n"; }
    public String getTexto() { return texto; }
}

class ConteoVisitor implements VisitorRecurso {
    private int libros = 0, revistas = 0, audiolibros = 0;
    @Override public void visitar(Libro l)      { libros++; }
    @Override public void visitar(Revista r)    { revistas++; }
    @Override public void visitar(Audiolibro a) { audiolibros++; }
    @Override public String toString() { return "Libros: " + libros + ", Revistas: " + revistas + ", Audiolibros: " + audiolibros; }
}

interface EstrategiaMulta {
    int calcular(int dias);
}

class MultaEstudiante implements EstrategiaMulta { @Override public int calcular(int dias) { return 100 * dias; } }
class MultaDocente implements EstrategiaMulta { @Override public int calcular(int dias) { return 50 * dias; } }
class MultaExterno implements EstrategiaMulta { @Override public int calcular(int dias) { return 200 * dias; } }

class SelectorMulta {
    public static EstrategiaMulta seleccionar(String socio) {
        return switch (socio.toLowerCase()) {
            case "estudiante" -> new MultaEstudiante();
            case "docente"    -> new MultaDocente();
            default           -> new MultaExterno();
        };
    }
}

class SistemaBibliotecaImpl implements ISistemaBiblioteca {
    private Recurso[] recursos = new Recurso[500];
    private int n = 0;

    @Override public void agregar(Recurso r) { if (n < recursos.length) { recursos[n] = r; n++; } }

    @Override public String catalogo() {
        CatalogoVisitor v = new CatalogoVisitor();
        for (int i = 0; i < n; i++) recursos[i].aceptar(v);
        return "=== Catalogo ===\n" + v.getTexto();
    }

    @Override public String conteo() {
        ConteoVisitor v = new ConteoVisitor();
        for (int i = 0; i < n; i++) recursos[i].aceptar(v);
        return v.toString();
    }
}
