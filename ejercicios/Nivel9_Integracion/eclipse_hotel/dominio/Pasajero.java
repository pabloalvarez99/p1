package dominio;

/**
 * Cada categoria "sabe" si puede alojarse y como se aloja (polimorfismo, sin instanceof).
 */
public abstract class Pasajero {
    protected String nombre;

    protected Pasajero(String nombre) { this.nombre = nombre; }

    public String getNombre() { return nombre; }

    public abstract String categoria();
    public abstract boolean puedeAlojarse(Habitacion h);
    public abstract void alojarEn(Habitacion h);

    @Override public String toString() { return categoria() + " " + nombre; }
}
