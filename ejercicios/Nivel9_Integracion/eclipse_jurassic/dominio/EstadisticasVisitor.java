package dominio;

import logica.VisitorDinosaurio;

/**
 * Una sola pasada: cuenta por hemisferio x especie y rastrea los records
 * (mas pesado/alto/veloz) por seleccion directa. Sin instanceof, sin ciclos anidados.
 * Indices especie: 0 Tirano, 1 Trice, 2 Velo, 3 Brachio.
 */
public class EstadisticasVisitor implements VisitorDinosaurio {
    private int[] norte = new int[4];
    private int[] sur = new int[4];
    private Dinosaurio masPesado;
    private Dinosaurio masAlto;
    private Dinosaurio masVeloz;

    @Override public void visitar(Tiranosaurio t)  { registrar(t, 0); }
    @Override public void visitar(Triceratops t)   { registrar(t, 1); }
    @Override public void visitar(Velociraptor v)  { registrar(v, 2); }
    @Override public void visitar(Brachiosaurus b) { registrar(b, 3); }

    private void registrar(Dinosaurio d, int especie) {
        if (d.getRegion().equalsIgnoreCase("norte")) norte[especie]++;
        else sur[especie]++;
        actualizarRecords(d);
    }

    private void actualizarRecords(Dinosaurio d) {
        if (masPesado == null || d.getPeso() > masPesado.getPeso()) masPesado = d;
        if (masAlto == null || d.getAltura() > masAlto.getAltura()) masAlto = d;
        if (masVeloz == null || d.getVelocidad() > masVeloz.getVelocidad()) masVeloz = d;
    }

    public int[] getNorte() { return norte; }
    public int[] getSur() { return sur; }
    public Dinosaurio getMasPesado() { return masPesado; }
    public Dinosaurio getMasAlto() { return masAlto; }
    public Dinosaurio getMasVeloz() { return masVeloz; }
}
