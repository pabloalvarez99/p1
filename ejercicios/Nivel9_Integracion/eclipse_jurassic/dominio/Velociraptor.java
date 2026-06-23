package dominio;

import logica.VisitorDinosaurio;

public class Velociraptor extends Dinosaurio {
    private double distanciaRecorrida;   // km

    public Velociraptor(int id, double peso, double altura, double velocidad, String region, double distanciaRecorrida) {
        super(id, peso, altura, velocidad, region);
        this.distanciaRecorrida = distanciaRecorrida;
    }

    public double getDistanciaRecorrida() { return distanciaRecorrida; }

    @Override public String especie() { return "Velociraptor"; }
    @Override public void aceptar(VisitorDinosaurio v) { v.visitar(this); }
}
