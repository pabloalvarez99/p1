package dominio;

import logica.VisitorMedicamento;

public class Marca extends Medicamento {
    private String laboratorio;
    public Marca(String codigo, String nombre, int precio, String laboratorio) { super(codigo, nombre, precio); this.laboratorio = laboratorio; }
    @Override public String tipo() { return "MARCA"; }
    @Override public int ingreso() { return base(); }
    @Override public void aceptar(VisitorMedicamento v) { v.visitar(this); }
}
