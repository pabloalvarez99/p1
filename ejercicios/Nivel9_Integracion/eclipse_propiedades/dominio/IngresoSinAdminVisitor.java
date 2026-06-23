package dominio;

import logica.VisitorBienRaiz;

/**
 * Comision percibida SIN administracion, acumulada por tipo.
 * comision = arriendoMensual * %comision; cada tipo tiene su formula y condiciones.
 */
public class IngresoSinAdminVisitor implements VisitorBienRaiz {
    private double casaIndependiente = 0;
    private double casaCondominio = 0;
    private double casaUsoComercial = 0;
    private double departamento = 0;
    private double espacioComercial = 0;

    @Override public void visitar(CasaIndependiente c) {
        double mensual = c.getAvaluo() * 0.06 / 12 + 3 * c.getAseoMunicipal();
        casaIndependiente += mensual * 0.50;
    }

    @Override public void visitar(CasaCondominio c) {
        double mensual = c.getAvaluo() * 0.05 / 12 + c.getGastosComunes();
        casaCondominio += mensual * 0.60;
    }

    @Override public void visitar(CasaUsoComercial c) {
        double mensual = c.getAvaluo() * 0.02 / 12;
        if (c.getTipoPatente().equalsIgnoreCase("Alcoholes")) mensual *= 1.30;
        casaUsoComercial += mensual * 0.70;
    }

    @Override public void visitar(Departamento d) {
        double mensual = d.getAvaluo() * 0.035 / 12;
        if (d.getPiso() >= 5) mensual *= 1.20;
        departamento += mensual * 0.30;
    }

    @Override public void visitar(EspacioComercial e) {
        double mensual = e.getAvaluo() * 0.03 / 12;
        if (esComercialOProfesional(e.getTipoPatente())) mensual *= 1.25;
        espacioComercial += mensual * 0.80;
    }

    private boolean esComercialOProfesional(String patente) {
        return patente.equalsIgnoreCase("Comercial") || patente.equalsIgnoreCase("Profesional");
    }

    public double getCasaIndependiente() { return casaIndependiente; }
    public double getCasaCondominio() { return casaCondominio; }
    public double getCasaUsoComercial() { return casaUsoComercial; }
    public double getDepartamento() { return departamento; }
    public double getEspacioComercial() { return espacioComercial; }
}
