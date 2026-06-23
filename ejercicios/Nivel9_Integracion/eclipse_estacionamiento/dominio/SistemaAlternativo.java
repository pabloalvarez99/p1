package dominio;

public class SistemaAlternativo extends SistemaBase {
    @Override
    protected int minutosEfectivos(int acumulado) {
        return acumulado >= 10 ? acumulado : 0;   // < 10 min cuenta como 0
    }
}
