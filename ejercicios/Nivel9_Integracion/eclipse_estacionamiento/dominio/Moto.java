package dominio;

import logica.VisitorVehiculo;

public class Moto extends Vehiculo {
    private int cilindrada;   // cc

    public Moto(String rut, String nombre, String patente, String modelo, int cilindrada) {
        super(rut, nombre, patente, modelo);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() { return cilindrada; }

    @Override public String tipo() { return "MOTO"; }
    @Override public void aceptar(VisitorVehiculo v) { v.visitar(this); }
}
