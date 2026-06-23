package dominio;

import logica.VisitorBienRaiz;

public class CasaCondominio extends BienRaiz {
    private String letra;
    private double gastosComunes;

    public CasaCondominio(String calle, String numero, String comuna, double avaluo, String letra, double gastosComunes) {
        super(calle, numero, comuna, avaluo);
        this.letra = letra;
        this.gastosComunes = gastosComunes;
    }

    public double getGastosComunes() { return gastosComunes; }

    @Override public void aceptar(VisitorBienRaiz v) { v.visitar(this); }
}
