package dominio;

public class SistemaClasificatorio extends SistemaBase {
    // Solo cuentan los que jugaron al menos 3 partidas (si no, 0 -> sin premio)
    @Override
    protected int partidasEfectivas(int acumulado) { return acumulado >= 3 ? acumulado : 0; }
}
