import java.util.ArrayList;

public class Pokemon {
    private String nombre, habitat, tipo, estado;
    private double porc;
    private int vida, atk, def, atkEsp, defEsp, vel;

    public Pokemon(String n, String h, double p, int v, int a, int d, int ae, int de, int ve, String t) {
        nombre = n; habitat = h; porc = p;
        vida = v; atk = a; def = d;
        atkEsp = ae; defEsp = de; vel = ve;
        tipo = t; estado = "Vivo";
    }

    public String getNombre()  { return nombre; }
    public String getHabitat() { return habitat; }
    public String getTipo()    { return tipo; }
    public String getEstado()  { return estado; }
    public double getPorc()    { return porc; }
    public void setEstado(String e) { estado = e; }

    public int stats()  { return vida + atk + def + atkEsp + defEsp + vel; }
    public boolean vivo() { return estado.equals("Vivo"); }
    public void curar()     { estado = "Vivo"; }
    public void debilitar() { estado = "Debilitado"; }

    // copia limpia para no compartir referencias entre pokedex/jugador/lider
    public Pokemon copia() {
        Pokemon c = new Pokemon(nombre, habitat, porc, vida, atk, def, atkEsp, defEsp, vel, tipo);
        c.estado = estado;
        return c;
    }

    public String linea() { return nombre + "|" + tipo + "|Stats totales: " + stats(); }

    public static Pokemon buscar(ArrayList<Pokemon> lista, String n) {
        for (Pokemon p : lista) if (p.nombre.equals(n)) return p;
        return null;
    }
}
