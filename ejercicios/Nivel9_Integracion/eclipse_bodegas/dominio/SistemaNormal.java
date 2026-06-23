package dominio;

public class SistemaNormal extends SistemaBase {
    @Override
    protected int diasEfectivos(int acumulado) { return acumulado; }
}
