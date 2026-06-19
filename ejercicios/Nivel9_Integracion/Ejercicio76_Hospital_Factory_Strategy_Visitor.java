/*
 * Nivel 9 — Ejercicio 76: Hospital triage (Factory + Strategy + Visitor)
 *
 * ENUNCIADO:
 *   Leer data/pacientes.txt ("tipo;nombre;edad;gravedad"). Factory crea
 *   Adulto/Pediatrico/Geriatrico. Visitor: censo por tipo + edad promedio.
 *   Strategy: tiempo de espera segun gravedad (alta 0, media 30, baja 60),
 *   elegido por selector y aplicado paciente a paciente.
 *
 * SALIDA ESPERADA:
 *   === Pacientes ===
 *   Adulto Ana (30)
 *   Pediatrico Beto (8)
 *   Geriatrico Cata (75)
 *   Adulto Dani (45)
 *   Censo -> Adultos: 2, Pediatricos: 1, Geriatricos: 1
 *   Edad promedio: 39.5
 *   Ana: espera 0 min
 *   Beto: espera 30 min
 *   Cata: espera 60 min
 *   Dani: espera 0 min
 *
 * COMPILAR/CORRER (desde esta carpeta):
 *   javac Ejercicio76_Hospital_Factory_Strategy_Visitor.java && java Ejercicio76_Hospital_Factory_Strategy_Visitor
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio76_Hospital_Factory_Strategy_Visitor {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "data/pacientes.txt";
        Paciente[] pacientes = cargar(ruta);

        CensoPacienteVisitor censo = new CensoPacienteVisitor();
        aplicar(pacientes, censo);

        System.out.print(reporte(pacientes));
        System.out.println(censo);
        System.out.println("Edad promedio: " + censo.getPromedioEdad());
        imprimirEsperas(pacientes);
    }

    private static Paciente[] cargar(String ruta) throws FileNotFoundException {
        Paciente[] arr = new Paciente[200];
        int n = 0;
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String[] p = linea.split(";");
            arr[n] = PacienteFactory.crear(p[0], p[1], Integer.parseInt(p[2]), p[3]);
            n++;
        }
        sc.close();
        return java.util.Arrays.copyOf(arr, n);
    }

    private static void aplicar(Paciente[] pacientes, VisitorPaciente v) {
        for (Paciente p : pacientes) p.aceptar(v);
    }

    private static String reporte(Paciente[] pacientes) {
        String r = "=== Pacientes ===\n";
        for (Paciente p : pacientes) r += p + "\n";
        return r;
    }

    private static void imprimirEsperas(Paciente[] pacientes) {
        for (Paciente p : pacientes) {
            int min = SelectorEspera.seleccionar(p.getGravedad()).minutos();   // Strategy
            System.out.println(p.getNombre() + ": espera " + min + " min");
        }
    }
}

interface VisitorPaciente {
    void visitar(Adulto a);
    void visitar(Pediatrico p);
    void visitar(Geriatrico g);
}

abstract class Paciente {
    protected String nombre;
    protected int edad;
    protected String gravedad;
    protected Paciente(String nombre, int edad, String gravedad) {
        this.nombre = nombre; this.edad = edad; this.gravedad = gravedad;
    }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getGravedad() { return gravedad; }
    public abstract String tipo();
    public abstract void aceptar(VisitorPaciente v);
    @Override public String toString() { return tipo() + " " + nombre + " (" + edad + ")"; }
}

class Adulto extends Paciente {
    public Adulto(String n, int e, String g) { super(n, e, g); }
    @Override public String tipo() { return "Adulto"; }
    @Override public void aceptar(VisitorPaciente v) { v.visitar(this); }
}

class Pediatrico extends Paciente {
    public Pediatrico(String n, int e, String g) { super(n, e, g); }
    @Override public String tipo() { return "Pediatrico"; }
    @Override public void aceptar(VisitorPaciente v) { v.visitar(this); }
}

class Geriatrico extends Paciente {
    public Geriatrico(String n, int e, String g) { super(n, e, g); }
    @Override public String tipo() { return "Geriatrico"; }
    @Override public void aceptar(VisitorPaciente v) { v.visitar(this); }
}

class PacienteFactory {
    public static Paciente crear(String tipo, String nombre, int edad, String gravedad) {
        return switch (tipo.toLowerCase()) {
            case "adulto"     -> new Adulto(nombre, edad, gravedad);
            case "pediatrico" -> new Pediatrico(nombre, edad, gravedad);
            case "geriatrico" -> new Geriatrico(nombre, edad, gravedad);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}

class CensoPacienteVisitor implements VisitorPaciente {
    private int adultos = 0, pediatricos = 0, geriatricos = 0;
    private int sumaEdad = 0, n = 0;
    @Override public void visitar(Adulto a)     { adultos++;     acumular(a.getEdad()); }
    @Override public void visitar(Pediatrico p) { pediatricos++; acumular(p.getEdad()); }
    @Override public void visitar(Geriatrico g) { geriatricos++; acumular(g.getEdad()); }
    private void acumular(int edad) { sumaEdad += edad; n++; }
    public double getPromedioEdad() { return n == 0 ? 0 : Math.round((sumaEdad * 100.0 / n)) / 100.0; }
    @Override public String toString() {
        return "Censo -> Adultos: " + adultos + ", Pediatricos: " + pediatricos + ", Geriatricos: " + geriatricos;
    }
}

interface EstrategiaEspera {
    int minutos();
}

class EsperaAlta implements EstrategiaEspera { @Override public int minutos() { return 0; } }
class EsperaMedia implements EstrategiaEspera { @Override public int minutos() { return 30; } }
class EsperaBaja implements EstrategiaEspera { @Override public int minutos() { return 60; } }

class SelectorEspera {
    public static EstrategiaEspera seleccionar(String gravedad) {
        return switch (gravedad.toLowerCase()) {
            case "alta"  -> new EsperaAlta();
            case "media" -> new EsperaMedia();
            default      -> new EsperaBaja();
        };
    }
}
