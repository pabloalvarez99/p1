package dominio;

public class SistemaNormal extends SistemaBase {
    @Override
    protected int unidadesEfectivas(int acumulado) { return acumulado; }
}
