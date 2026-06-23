package dominio;

public class SistemaMayorista extends SistemaBase {
    // Mayorista solo contabiliza ventas de 5 o mas unidades; el resto cuenta 0.
    @Override
    protected int unidadesEfectivas(int acumulado) { return acumulado >= 5 ? acumulado : 0; }
}
