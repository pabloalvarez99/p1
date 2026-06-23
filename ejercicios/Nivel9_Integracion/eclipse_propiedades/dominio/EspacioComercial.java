package dominio;

import logica.VisitorBienRaiz;

public class EspacioComercial extends BienRaiz {
    private String numeroLocal;
    private String tipoPatente;   // Comercial / Profesional / Alcoholes

    public EspacioComercial(String calle, String numero, String comuna, double avaluo, String numeroLocal, String tipoPatente) {
        super(calle, numero, comuna, avaluo);
        this.numeroLocal = numeroLocal;
        this.tipoPatente = tipoPatente;
    }

    public String getTipoPatente() { return tipoPatente; }

    @Override public void aceptar(VisitorBienRaiz v) { v.visitar(this); }
}
