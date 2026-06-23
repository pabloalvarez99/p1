package dominio;

import logica.VisitorPaquete;

public abstract class Paquete {
    protected String codigo;
    protected String rut;
    protected String nombreDueno;
    protected int dias = 0;

    protected Paquete(String codigo, String rut, String nombreDueno) {
        this.codigo = codigo;
        this.rut = rut;
        this.nombreDueno = nombreDueno;
    }

    public String getCodigo() { return codigo; }
    public String getRut() { return rut; }
    public int getDias() { return dias; }
    public void setDias(int dias) { this.dias = dias; }
    public void addDias(int d) { this.dias += d; }

    public abstract String tipo();
    public abstract void aceptar(VisitorPaquete v);

    public String linea() {
        return tipo() + ": " + codigo + " " + rut + " " + nombreDueno + " " + dias + " dias";
    }
}
