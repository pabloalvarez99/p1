package dominio;

import logica.VisitorMedicamento;

/**
 * Acumula el ingreso en un "bucket" por tipo (genericos/marca/controlados) para
 * el reporte AGRUPADO por tipo (estilo Property Boss). Sin instanceof.
 */
public class IngresoVisitor implements VisitorMedicamento {
    private int genericos = 0;
    private int marca = 0;
    private int controlados = 0;

    @Override public void visitar(Generico g)   { genericos += g.ingreso(); }
    @Override public void visitar(Marca m)      { marca += m.ingreso(); }
    @Override public void visitar(Controlado c) { controlados += c.ingreso(); }

    public int getGenericos() { return genericos; }
    public int getMarca() { return marca; }
    public int getControlados() { return controlados; }
    public int getTotal() { return genericos + marca + controlados; }
}
