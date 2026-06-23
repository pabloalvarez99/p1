package dominio;

public class SistemaNormal extends SistemaBase {
    @Override
    protected int produccionEfectiva(int acumulado) { return acumulado; }
}
