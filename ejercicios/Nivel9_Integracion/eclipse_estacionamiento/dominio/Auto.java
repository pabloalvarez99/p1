package dominio;

import logica.VisitorVehiculo;

public class Auto extends Vehiculo {
    private int cantAsientos;

    public Auto(String rut, String nombre, String patente, String modelo, int cantAsientos) {
        super(rut, nombre, patente, modelo);
        this.cantAsientos = cantAsientos;
    }

    public int getCantAsientos() { return cantAsientos; }

    @Override public String tipo() { return "AUTO"; }
    @Override public void aceptar(VisitorVehiculo v) { v.visitar(this); }
}
