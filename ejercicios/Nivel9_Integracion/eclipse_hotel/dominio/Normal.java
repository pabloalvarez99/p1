package dominio;

public class Normal extends Pasajero {
    public Normal(String nombre) { super(nombre); }

    @Override public String categoria() { return "NORMAL"; }

    // NORMAL si hay espacio (y no es exclusiva de un premium)
    @Override public boolean puedeAlojarse(Habitacion h) { return h.tieneEspacio(); }

    @Override public void alojarEn(Habitacion h) { h.agregar(this); }
}
