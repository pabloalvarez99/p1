package dominio;

import logica.VisitorBienRaiz;

public abstract class BienRaiz {
    protected String calle;
    protected String numero;
    protected String comuna;
    protected double avaluo;

    protected BienRaiz(String calle, String numero, String comuna, double avaluo) {
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
        this.avaluo = avaluo;
    }

    public double getAvaluo() { return avaluo; }

    public abstract void aceptar(VisitorBienRaiz v);
}
