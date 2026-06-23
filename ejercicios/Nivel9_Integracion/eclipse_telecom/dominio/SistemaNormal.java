package dominio;

public class SistemaNormal extends SistemaBase {
    @Override
    protected int gbEfectivos(int acumulado) { return acumulado; }   // cuenta todo
}
