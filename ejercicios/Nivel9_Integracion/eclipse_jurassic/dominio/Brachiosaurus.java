package dominio;

import logica.VisitorDinosaurio;

public class Brachiosaurus extends Dinosaurio {
    private double largoCuello;   // m

    public Brachiosaurus(int id, double peso, double altura, double velocidad, String region, double largoCuello) {
        super(id, peso, altura, velocidad, region);
        this.largoCuello = largoCuello;
    }

    public double getLargoCuello() { return largoCuello; }

    @Override public String especie() { return "Brachiosaurus"; }
    @Override public void aceptar(VisitorDinosaurio v) { v.visitar(this); }
}
