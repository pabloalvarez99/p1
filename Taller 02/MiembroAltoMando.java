import java.util.ArrayList;

public class MiembroAltoMando {
    private int numero;
    private String nombre;
    private ArrayList<Pokemon> pokemons = new ArrayList<>();

    public MiembroAltoMando(int num, String n) {
        numero = num; nombre = n;
    }

    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }
    public ArrayList<Pokemon> getPokemons() { return pokemons; }

    public void agregar(Pokemon p) { pokemons.add(p); }

    public void curarTodos() {
        for (Pokemon p : pokemons) p.curar();
    }
}
