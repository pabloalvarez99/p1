package dominio;

import logica.VisitorJugador;

public abstract class Jugador {
    protected String codigo;
    protected String rut;
    protected String nombre;
    protected int partidas = 0;
    protected double premio = 0;   // lo setea el PremioVisitor (visitor que muta)

    protected Jugador(String codigo, String rut, String nombre) {
        this.codigo = codigo;
        this.rut = rut;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public String getRut() { return rut; }
    public int getPartidas() { return partidas; }
    public void setPartidas(int p) { this.partidas = p; }
    public void addPartidas(int p) { this.partidas += p; }
    public double getPremio() { return premio; }
    public void setPremio(double p) { this.premio = p; }

    public abstract String tipo();
    public abstract void aceptar(VisitorJugador v);

    public String linea() {
        return tipo() + ": " + codigo + " " + nombre + " " + partidas + " partidas premio " + premio;
    }
}
