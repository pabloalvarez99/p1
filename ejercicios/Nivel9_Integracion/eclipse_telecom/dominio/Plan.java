package dominio;

import logica.VisitorPlan;

public abstract class Plan {
    protected String codigo;
    protected String rutCliente;
    protected String nombreCliente;
    protected int gb = 0;

    protected Plan(String codigo, String rutCliente, String nombreCliente) {
        this.codigo = codigo;
        this.rutCliente = rutCliente;
        this.nombreCliente = nombreCliente;
    }

    public String getCodigo() { return codigo; }
    public String getRutCliente() { return rutCliente; }
    public int getGb() { return gb; }
    public void setGb(int gb) { this.gb = gb; }
    public void addGb(int g) { this.gb += g; }

    public abstract String tipo();
    public abstract void aceptar(VisitorPlan v);

    public String linea() {
        return tipo() + ": " + codigo + " " + rutCliente + " " + nombreCliente + " " + gb + " GB";
    }
}
