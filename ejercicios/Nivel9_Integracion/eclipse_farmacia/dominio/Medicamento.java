package dominio;

import logica.VisitorMedicamento;

public abstract class Medicamento {
    protected String codigo;
    protected String nombre;
    protected int precio;
    protected int unidades = 0;

    protected Medicamento(String codigo, String nombre, int precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() { return codigo; }
    public int getUnidades() { return unidades; }
    public void setUnidades(int u) { this.unidades = u; }
    public void addUnidades(int u) { this.unidades += u; }

    public abstract String tipo();
    /** Ingreso por este medicamento (cada tipo puede aplicar recargo). */
    public abstract int ingreso();

    public abstract void aceptar(VisitorMedicamento v);

    protected int base() { return precio * unidades; }

    public String linea() {
        return tipo() + ": " + codigo + " " + nombre + " " + unidades + " u ingreso " + ingreso();
    }
}
