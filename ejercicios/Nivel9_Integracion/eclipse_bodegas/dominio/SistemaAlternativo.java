package dominio;

public class SistemaAlternativo extends SistemaBase {
    @Override
    protected int diasEfectivos(int acumulado) { return acumulado >= 3 ? acumulado : 0; }
}
