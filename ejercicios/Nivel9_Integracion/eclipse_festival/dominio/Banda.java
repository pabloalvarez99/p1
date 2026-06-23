package dominio;

import logica.VisitorBanda;

public abstract class Banda {
    protected String id;
    protected String rutManager;
    protected String nombreManager;
    protected int minutos = 0;
    protected double cachet = 0;   // lo setea el CachetVisitor (visitor que muta)

    protected Banda(String id, String rutManager, String nombreManager) {
        this.id = id;
        this.rutManager = rutManager;
        this.nombreManager = nombreManager;
    }

    public String getId() { return id; }
    public String getRutManager() { return rutManager; }
    public int getMinutos() { return minutos; }
    public void setMinutos(int m) { this.minutos = m; }
    public void addMinutos(int m) { this.minutos += m; }
    public double getCachet() { return cachet; }
    public void setCachet(double c) { this.cachet = c; }

    public abstract String tipo();
    public abstract void aceptar(VisitorBanda v);

    public String linea() {
        return tipo() + ": " + id + " " + rutManager + " " + nombreManager + " " + minutos + " min cachet " + cachet;
    }
}
