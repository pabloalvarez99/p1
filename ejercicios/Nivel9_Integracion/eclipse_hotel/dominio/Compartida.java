package dominio;

public class Compartida extends Habitacion {
    public Compartida(int capacidad) { super(capacidad); }
    @Override public String etiqueta() { return "Habitación Compartida (" + capacidad + "):"; }
}
