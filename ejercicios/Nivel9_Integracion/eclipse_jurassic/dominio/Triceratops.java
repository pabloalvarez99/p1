package dominio;

import logica.VisitorDinosaurio;

public class Triceratops extends Dinosaurio {
    private String plantaFavorita;   // "Helechos" / "Cicadaceas"

    public Triceratops(int id, double peso, double altura, double velocidad, String region, String plantaFavorita) {
        super(id, peso, altura, velocidad, region);
        this.plantaFavorita = plantaFavorita;
    }

    public String getPlantaFavorita() { return plantaFavorita; }

    @Override public String especie() { return "Triceratops"; }
    @Override public void aceptar(VisitorDinosaurio v) { v.visitar(this); }
}
