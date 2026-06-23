package dominio;

public class SistemaCertificado extends SistemaBase {
    // Solo certifica produccion de animales con al menos 5 unidades; si no, 0.
    @Override
    protected int produccionEfectiva(int acumulado) { return acumulado >= 5 ? acumulado : 0; }
}
