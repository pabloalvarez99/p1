package dominio;

import logica.VisitorPaquete;

public class Refrigerado extends Paquete {
    private double temperatura;

    public Refrigerado(String codigo, String rut, String nombre, double temperatura) {
        super(codigo, rut, nombre);
        this.temperatura = temperatura;
    }

    public double getTemperatura() { return temperatura; }

    @Override public String tipo() { return "REFRIGERADO"; }
    @Override public void aceptar(VisitorPaquete v) { v.visitar(this); }
}
