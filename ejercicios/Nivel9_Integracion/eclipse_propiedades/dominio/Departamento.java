package dominio;

import logica.VisitorBienRaiz;

public class Departamento extends BienRaiz {
    private int numeroDepto;   // formato PXX -> piso = numeroDepto / 100
    private String letraTorre;

    public Departamento(String calle, String numero, String comuna, double avaluo, int numeroDepto, String letraTorre) {
        super(calle, numero, comuna, avaluo);
        this.numeroDepto = numeroDepto;
        this.letraTorre = letraTorre;
    }

    public int getPiso() { return numeroDepto / 100; }   // 505 -> piso 5

    @Override public void aceptar(VisitorBienRaiz v) { v.visitar(this); }
}
