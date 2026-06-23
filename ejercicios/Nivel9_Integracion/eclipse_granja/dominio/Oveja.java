package dominio;

import logica.VisitorAnimal;

public class Oveja extends Animal {
    private int finura;
    public Oveja(String codigo, String rut, String nombre, int finura) { super(codigo, rut, nombre); this.finura = finura; }
    public int getFinura() { return finura; }
    @Override public String tipo() { return "OVEJA"; }
    @Override public int valorUnidad() { return 1000; }   // lana
    @Override public void aceptar(VisitorAnimal v) { v.visitar(this); }
}
