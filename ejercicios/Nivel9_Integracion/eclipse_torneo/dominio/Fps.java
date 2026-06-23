package dominio;

import logica.VisitorJugador;

public class Fps extends Jugador {
    private int precision;

    public Fps(String codigo, String rut, String nombre, int precision) {
        super(codigo, rut, nombre);
        this.precision = precision;
    }

    public int getPrecision() { return precision; }

    @Override public String tipo() { return "FPS"; }
    @Override public void aceptar(VisitorJugador v) { v.visitar(this); }
}
