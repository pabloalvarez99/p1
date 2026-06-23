package dominio;

import logica.VisitorAnimal;

public class Gallina extends Animal {
    private int edad;
    public Gallina(String codigo, String rut, String nombre, int edad) { super(codigo, rut, nombre); this.edad = edad; }
    public int getEdad() { return edad; }
    @Override public String tipo() { return "GALLINA"; }
    @Override public int valorUnidad() { return 200; }    // huevo
    @Override public void aceptar(VisitorAnimal v) { v.visitar(this); }
}
