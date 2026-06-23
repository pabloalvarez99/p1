package dominio;

import logica.VisitorBanda;

public class Electronica extends Banda {
    private int bpm;

    public Electronica(String id, String rut, String nombre, int bpm) {
        super(id, rut, nombre);
        this.bpm = bpm;
    }

    public int getBpm() { return bpm; }

    @Override public String tipo() { return "ELECTRONICA"; }
    @Override public void aceptar(VisitorBanda v) { v.visitar(this); }
}
