package dominio;

import logica.VisitorEstudiante;

/**
 * Recauda el pago total (con beca) y el total pagado solo por estudiantes Pregrado.
 * Cada tipo aporta su pago (factorBeca polimorfico); el filtro Pregrado vive en su visitar.
 */
public class PagoVisitor implements VisitorEstudiante {
    private double total = 0;
    private double totalPregrado = 0;

    @Override public void visitar(Pregrado p)    { double v = p.pago(); total += v; totalPregrado += v; }
    @Override public void visitar(Postgrado p)   { total += p.pago(); }
    @Override public void visitar(Intercambio i) { total += i.pago(); }

    public double getTotal() { return total; }
    public double getTotalPregrado() { return totalPregrado; }
}
