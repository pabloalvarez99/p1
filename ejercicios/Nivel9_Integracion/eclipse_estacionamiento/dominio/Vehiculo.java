package dominio;

import logica.VisitorVehiculo;

public abstract class Vehiculo {
    protected String rut;
    protected String nombreDueno;
    protected String patente;
    protected String modelo;
    protected int minutos = 0;   // acumulado / efectivo tras politica

    protected Vehiculo(String rut, String nombreDueno, String patente, String modelo) {
        this.rut = rut;
        this.nombreDueno = nombreDueno;
        this.patente = patente;
        this.modelo = modelo;
    }

    public String getRut() { return rut; }
    public String getPatente() { return patente; }
    public int getMinutos() { return minutos; }
    public void setMinutos(int minutos) { this.minutos = minutos; }
    public void addMinutos(int m) { this.minutos += m; }

    public abstract String tipo();                      // AUTO / CAMION / MOTO
    public abstract void aceptar(VisitorVehiculo v);

    // linea de listado: "TIPO: patente rut nombre min minutos"
    public String linea() {
        return tipo() + ": " + patente + " " + rut + " " + nombreDueno + " " + minutos + " minutos";
    }
}
