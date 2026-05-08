import java.util.ArrayList;

public class Lider {
    private int numero, cant;
    private String nombre, estado;
    private ArrayList<Pokemon> pokemons = new ArrayList<>();

    public Lider(int num, String n, String est, int c) {
        numero = num; nombre = n; estado = est; cant = c;
    }

    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }
    public String getEstado() { return estado; }
    public ArrayList<Pokemon> getPokemons() { return pokemons; }
    public void setEstado(String e) { estado = e; }

    public void agregar(Pokemon p) { pokemons.add(p); }
    public void derrotar() { estado = "Derrotado"; }
    public boolean estaDerrotado() { return estado.equals("Derrotado"); }

    public void curarTodos() {
        for (Pokemon p : pokemons) p.curar();
    }
}
