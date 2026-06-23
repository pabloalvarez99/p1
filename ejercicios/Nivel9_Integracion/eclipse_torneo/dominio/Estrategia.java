package dominio;

import logica.VisitorJugador;

public class Estrategia extends Jugador {
    private int apm;   // acciones por minuto

    public Estrategia(String codigo, String rut, String nombre, int apm) {
        super(codigo, rut, nombre);
        this.apm = apm;
    }

    public int getApm() { return apm; }

    @Override public String tipo() { return "ESTRATEGIA"; }
    @Override public void aceptar(VisitorJugador v) { v.visitar(this); }
}
