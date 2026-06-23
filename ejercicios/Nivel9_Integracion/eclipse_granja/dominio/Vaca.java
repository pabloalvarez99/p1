package dominio;

import logica.VisitorAnimal;

public class Vaca extends Animal {
    private String raza;
    public Vaca(String codigo, String rut, String nombre, String raza) { super(codigo, rut, nombre); this.raza = raza; }
    public String getRaza() { return raza; }
    @Override public String tipo() { return "VACA"; }
    @Override public int valorUnidad() { return 500; }    // leche
    @Override public void aceptar(VisitorAnimal v) { v.visitar(this); }
}
