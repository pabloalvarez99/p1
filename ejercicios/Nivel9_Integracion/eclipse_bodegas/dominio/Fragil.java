package dominio;

import logica.VisitorPaquete;

public class Fragil extends Paquete {
    private int nivelFragilidad;

    public Fragil(String codigo, String rut, String nombre, int nivelFragilidad) {
        super(codigo, rut, nombre);
        this.nivelFragilidad = nivelFragilidad;
    }

    public int getNivelFragilidad() { return nivelFragilidad; }

    @Override public String tipo() { return "FRAGIL"; }
    @Override public void aceptar(VisitorPaquete v) { v.visitar(this); }
}
