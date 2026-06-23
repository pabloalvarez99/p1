package dominio;

import logica.VisitorMedicamento;

public class Generico extends Medicamento {
    private String bioequivalente;
    public Generico(String codigo, String nombre, int precio, String bioequivalente) { super(codigo, nombre, precio); this.bioequivalente = bioequivalente; }
    @Override public String tipo() { return "GENERICO"; }
    @Override public int ingreso() { return base(); }
    @Override public void aceptar(VisitorMedicamento v) { v.visitar(this); }
}
