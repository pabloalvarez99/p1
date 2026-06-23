package dominio;

import logica.VisitorBienRaiz;

public class CasaUsoComercial extends BienRaiz {
    private String tipoPatente;   // Comercial / Profesional / Alcoholes

    public CasaUsoComercial(String calle, String numero, String comuna, double avaluo, String tipoPatente) {
        super(calle, numero, comuna, avaluo);
        this.tipoPatente = tipoPatente;
    }

    public String getTipoPatente() { return tipoPatente; }

    @Override public void aceptar(VisitorBienRaiz v) { v.visitar(this); }
}
