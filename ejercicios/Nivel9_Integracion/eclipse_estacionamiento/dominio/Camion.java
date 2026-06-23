package dominio;

import logica.VisitorVehiculo;

public class Camion extends Vehiculo {
    private double kilos;   // peso que soporta, en kilos

    public Camion(String rut, String nombre, String patente, String modelo, double kilos) {
        super(rut, nombre, patente, modelo);
        this.kilos = kilos;
    }

    public double getToneladas() { return kilos / 1000.0; }

    @Override public String tipo() { return "CAMION"; }
    @Override public void aceptar(VisitorVehiculo v) { v.visitar(this); }
}
