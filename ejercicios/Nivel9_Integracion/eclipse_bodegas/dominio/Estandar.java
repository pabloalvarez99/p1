package dominio;

import logica.VisitorPaquete;

public class Estandar extends Paquete {
    private double volumen;

    public Estandar(String codigo, String rut, String nombre, double volumen) {
        super(codigo, rut, nombre);
        this.volumen = volumen;
    }

    public double getVolumen() { return volumen; }

    @Override public String tipo() { return "ESTANDAR"; }
    @Override public void aceptar(VisitorPaquete v) { v.visitar(this); }
}
