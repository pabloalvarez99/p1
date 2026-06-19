// Solución de referencia — mock-prueba2-rpg (Escuadrón). Mira solo después de intentar.
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolEscuadron {
    public static void main(String[] args) throws FileNotFoundException {
        String ruta = args.length > 0 ? args[0] : "escuadron.txt";
        ISistemaJuego sistema = new SistemaJuegoImpl();
        cargar(sistema, ruta);

        System.out.print(sistema.reporte());
        System.out.println("Censo -> " + sistema.censo());
        System.out.println("Vida total: " + sistema.vidaTotal());
        System.out.print(sistema.reporteDanio(5));
    }

    private static void cargar(ISistemaJuego s, String ruta) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ruta));
        while (sc.hasNextLine()) {
            String l = sc.nextLine().trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            s.reclutar(PersonajeFactory.crear(p[0], p[1], Integer.parseInt(p[2])));
        }
        sc.close();
    }
}

interface ISistemaJuego {
    void reclutar(Personaje p);
    String censo();
    int vidaTotal();
    String reporte();
    String reporteDanio(int nivel);
}

interface VisitorPersonaje {
    void visitar(Guerrero g);
    void visitar(Mago m);
    void visitar(Arquero a);
}

abstract class Personaje {
    protected String nombre;
    protected int vida;
    protected Personaje(String nombre, int vida) { this.nombre = nombre; this.vida = vida; }
    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public abstract String tipo();
    public abstract void aceptar(VisitorPersonaje v);
    @Override public String toString() { return tipo() + " " + nombre + " (" + vida + " HP)"; }
}

class Guerrero extends Personaje {
    public Guerrero(String n, int v) { super(n, v); }
    @Override public String tipo() { return "Guerrero"; }
    @Override public void aceptar(VisitorPersonaje v) { v.visitar(this); }
}

class Mago extends Personaje {
    public Mago(String n, int v) { super(n, v); }
    @Override public String tipo() { return "Mago"; }
    @Override public void aceptar(VisitorPersonaje v) { v.visitar(this); }
}

class Arquero extends Personaje {
    public Arquero(String n, int v) { super(n, v); }
    @Override public String tipo() { return "Arquero"; }
    @Override public void aceptar(VisitorPersonaje v) { v.visitar(this); }
}

class PersonajeFactory {
    public static Personaje crear(String clase, String nombre, int vida) {
        return switch (clase.toLowerCase()) {
            case "guerrero" -> new Guerrero(nombre, vida);
            case "mago"     -> new Mago(nombre, vida);
            case "arquero"  -> new Arquero(nombre, vida);
            default -> throw new IllegalArgumentException("Clase no valida: " + clase);
        };
    }
}

class CensoVisitor implements VisitorPersonaje {
    private int guerreros = 0, magos = 0, arqueros = 0;
    private int vida = 0;
    @Override public void visitar(Guerrero g) { guerreros++; vida += g.getVida(); }
    @Override public void visitar(Mago m)     { magos++;     vida += m.getVida(); }
    @Override public void visitar(Arquero a)  { arqueros++;  vida += a.getVida(); }
    public int getVida() { return vida; }
    public String conteo() { return "Guerreros: " + guerreros + ", Magos: " + magos + ", Arqueros: " + arqueros; }
}

interface EstrategiaAtaque {
    int danio(int nivel);
    String estilo();
}

class AtaqueCuerpo implements EstrategiaAtaque {
    @Override public int danio(int nivel) { return nivel * 10; }
    @Override public String estilo() { return "cuerpo"; }
}
class AtaqueMagico implements EstrategiaAtaque {
    @Override public int danio(int nivel) { return nivel * 8 + 20; }
    @Override public String estilo() { return "magico"; }
}
class AtaqueDistancia implements EstrategiaAtaque {
    @Override public int danio(int nivel) { return nivel * 7; }
    @Override public String estilo() { return "distancia"; }
}

class SelectorAtaque {
    public static EstrategiaAtaque seleccionar(String clase) {
        return switch (clase.toLowerCase()) {
            case "guerrero" -> new AtaqueCuerpo();
            case "mago"     -> new AtaqueMagico();
            default         -> new AtaqueDistancia();
        };
    }
}

class SistemaJuegoImpl implements ISistemaJuego {
    private Personaje[] personajes = new Personaje[200];
    private int n = 0;

    @Override public void reclutar(Personaje p) { if (n < personajes.length) { personajes[n] = p; n++; } }

    private CensoVisitor visitar() {
        CensoVisitor v = new CensoVisitor();
        for (int i = 0; i < n; i++) personajes[i].aceptar(v);
        return v;
    }

    @Override public String censo() { return visitar().conteo(); }
    @Override public int vidaTotal() { return visitar().getVida(); }

    @Override public String reporte() {
        String r = "=== Escuadron ===\n";
        for (int i = 0; i < n; i++) r += personajes[i] + "\n";
        return r;
    }

    @Override public String reporteDanio(int nivel) {
        String r = "";
        for (int i = 0; i < n; i++) {
            EstrategiaAtaque e = SelectorAtaque.seleccionar(personajes[i].tipo());
            r += "Danio " + personajes[i].getNombre() + " (" + e.estilo() + "): " + e.danio(nivel) + "\n";
        }
        return r;
    }
}
