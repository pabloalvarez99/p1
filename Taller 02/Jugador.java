import java.util.ArrayList;

public class Jugador {
    private String apodo;
    private String ultimaMedalla = "none";
    private ArrayList<Pokemon> pokemons = new ArrayList<>();

    public Jugador(String a) { apodo = a; }

    public String getApodo() { return apodo; }
    public String getUltimaMedalla() { return ultimaMedalla; }
    public ArrayList<Pokemon> getPokemons() { return pokemons; }
    public void setUltimaMedalla(String m) { ultimaMedalla = m; }

    public void agregar(Pokemon p) { pokemons.add(p); }

    public boolean tiene(String n) {
        for (Pokemon p : pokemons) if (p.getNombre().equals(n)) return true;
        return false;
    }

    // primeros 6 = equipo
    public int cantEquipo() { return Math.min(6, pokemons.size()); }

    public boolean equipoMuerto() {
        int lim = cantEquipo();
        for (int i = 0; i < lim; i++) if (pokemons.get(i).vivo()) return false;
        return true;
    }

    public void curarTodos() {
        for (Pokemon p : pokemons) p.curar();
    }

    public boolean intercambiar(int a, int b) {
        if (a < 0 || b < 0 || a >= pokemons.size() || b >= pokemons.size()) return false;
        Pokemon t = pokemons.get(a);
        pokemons.set(a, pokemons.get(b));
        pokemons.set(b, t);
        return true;
    }

    public Pokemon primerVivoEquipo() {
        int lim = cantEquipo();
        for (int i = 0; i < lim; i++) if (pokemons.get(i).vivo()) return pokemons.get(i);
        return null;
    }

    public boolean tieneTodasLasMedallas(ArrayList<Lider> lideres) {
        for (Lider l : lideres) if (!l.estaDerrotado()) return false;
        return true;
    }
}
