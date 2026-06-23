package dominio;

import logica.VisitorDinosaurio;

public class Tiranosaurio extends Dinosaurio {
    private int cicatrices;

    public Tiranosaurio(int id, double peso, double altura, double velocidad, String region, int cicatrices) {
        super(id, peso, altura, velocidad, region);
        this.cicatrices = cicatrices;
    }

    public int getCicatrices() { return cicatrices; }

    @Override public String especie() { return "Tiranosaurio"; }
    @Override public void aceptar(VisitorDinosaurio v) { v.visitar(this); }
}
