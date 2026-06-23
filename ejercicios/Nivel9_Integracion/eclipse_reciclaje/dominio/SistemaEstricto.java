package dominio;

public class SistemaEstricto extends SistemaBase {
    @Override
    protected int kilosEfectivos(int acumulado) { return acumulado >= 5 ? acumulado : 0; }
}
