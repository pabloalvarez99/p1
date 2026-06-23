package dominio;

public class SistemaReducido extends SistemaBase {
    @Override
    protected int minutosEfectivos(int acumulado) { return acumulado >= 20 ? acumulado : 0; }
}
