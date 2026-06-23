package dominio;

import logica.VisitorJugador;

public class Moba extends Jugador {
    private int rango;

    public Moba(String codigo, String rut, String nombre, int rango) {
        super(codigo, rut, nombre);
        this.rango = rango;
    }

    public int getRango() { return rango; }

    @Override public String tipo() { return "MOBA"; }
    @Override public void aceptar(VisitorJugador v) { v.visitar(this); }
}
