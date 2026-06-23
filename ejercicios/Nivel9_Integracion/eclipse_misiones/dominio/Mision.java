package dominio;

import logica.VisitorMision;

public abstract class Mision {
    protected String nombre;
    protected int duracion;
    protected double presupuesto;
    protected String nivel;

    protected Mision(String nombre, int duracion, double presupuesto, String nivel) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.presupuesto = presupuesto;
        this.nivel = nivel;
    }

    public String getNombre() { return nombre; }
    public int getDuracion() { return duracion; }
    public double getPresupuesto() { return presupuesto; }
    public String getNivel() { return nivel; }

    public abstract void aceptar(VisitorMision v);
}
