package dominio;

import logica.VisitorMaterial;

public abstract class Material {
    protected String codigo;
    protected String rutProveedor;
    protected String nombreProveedor;
    protected int kilos = 0;

    protected Material(String codigo, String rutProveedor, String nombreProveedor) {
        this.codigo = codigo;
        this.rutProveedor = rutProveedor;
        this.nombreProveedor = nombreProveedor;
    }

    public String getCodigo() { return codigo; }
    public String getRutProveedor() { return rutProveedor; }
    public int getKilos() { return kilos; }
    public void setKilos(int k) { this.kilos = k; }
    public void addKilos(int k) { this.kilos += k; }

    public abstract String tipo();
    public abstract void aceptar(VisitorMaterial v);

    public String linea() {
        return tipo() + ": " + codigo + " " + rutProveedor + " " + nombreProveedor + " " + kilos + " kg";
    }
}
