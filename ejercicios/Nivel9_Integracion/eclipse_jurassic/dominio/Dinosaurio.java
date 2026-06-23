package dominio;

import logica.VisitorDinosaurio;

public abstract class Dinosaurio {
    protected int id;
    protected double peso;
    protected double altura;
    protected double velocidad;
    protected String region;   // "norte" / "sur"

    protected Dinosaurio(int id, double peso, double altura, double velocidad, String region) {
        this.id = id;
        this.peso = peso;
        this.altura = altura;
        this.velocidad = velocidad;
        this.region = region;
    }

    public int getId() { return id; }
    public double getPeso() { return peso; }
    public double getAltura() { return altura; }
    public double getVelocidad() { return velocidad; }
    public String getRegion() { return region; }

    public abstract String especie();
    public abstract void aceptar(VisitorDinosaurio v);
}
