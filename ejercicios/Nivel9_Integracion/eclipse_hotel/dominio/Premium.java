package dominio;

public class Premium extends Pasajero {
    public Premium(String nombre) { super(nombre); }

    @Override public String categoria() { return "PREMIUM"; }

    // PREMIUM solo si la habitacion esta vacia (no comparte con nadie)
    @Override public boolean puedeAlojarse(Habitacion h) { return h.estaVacia(); }

    @Override public void alojarEn(Habitacion h) {
        h.agregar(this);
        h.hacerExclusiva();   // nadie mas entra
    }
}
