package dominio;

import logica.VisitorBienRaiz;

public class CasaIndependiente extends BienRaiz {
    private double aseoMunicipal;

    public CasaIndependiente(String calle, String numero, String comuna, double avaluo, double aseoMunicipal) {
        super(calle, numero, comuna, avaluo);
        this.aseoMunicipal = aseoMunicipal;
    }

    public double getAseoMunicipal() { return aseoMunicipal; }

    @Override public void aceptar(VisitorBienRaiz v) { v.visitar(this); }
}
