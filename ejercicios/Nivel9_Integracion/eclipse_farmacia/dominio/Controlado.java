package dominio;

import logica.VisitorMedicamento;

public class Controlado extends Medicamento {
    private int receta;
    public Controlado(String codigo, String nombre, int precio, int receta) { super(codigo, nombre, precio); this.receta = receta; }
    public int getReceta() { return receta; }
    @Override public String tipo() { return "CONTROLADO"; }
    @Override public int ingreso() { return (int) (base() * 1.5); }   // recargo 50% por manejo
    @Override public void aceptar(VisitorMedicamento v) { v.visitar(this); }
}
