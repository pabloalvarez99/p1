package dominio;

import logica.VisitorBanda;

public class Jazz extends Banda {
    private int integrantes;

    public Jazz(String id, String rut, String nombre, int integrantes) {
        super(id, rut, nombre);
        this.integrantes = integrantes;
    }

    public int getIntegrantes() { return integrantes; }

    @Override public String tipo() { return "JAZZ"; }
    @Override public void aceptar(VisitorBanda v) { v.visitar(this); }
}
