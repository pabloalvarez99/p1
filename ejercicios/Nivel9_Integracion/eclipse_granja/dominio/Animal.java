package dominio;

import logica.VisitorAnimal;

public abstract class Animal {
    protected String codigo;
    protected String rutDueno;
    protected String nombreDueno;
    protected int produccion = 0;   // unidades acumuladas

    protected Animal(String codigo, String rutDueno, String nombreDueno) {
        this.codigo = codigo;
        this.rutDueno = rutDueno;
        this.nombreDueno = nombreDueno;
    }

    public String getCodigo() { return codigo; }
    public String getRutDueno() { return rutDueno; }
    public int getProduccion() { return produccion; }
    public void setProduccion(int p) { this.produccion = p; }
    public void addProduccion(int p) { this.produccion += p; }

    public abstract String tipo();
    public abstract int valorUnidad();
    public abstract void aceptar(VisitorAnimal v);

    public int valor() { return produccion * valorUnidad(); }

    public String linea() {
        return tipo() + ": " + codigo + " " + nombreDueno + " " + produccion + " u valor " + valor();
    }
}
