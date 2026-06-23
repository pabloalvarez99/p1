package dominio;

public class SistemaNormal extends SistemaBase {
    @Override
    protected int partidasEfectivas(int acumulado) { return acumulado; }
}
