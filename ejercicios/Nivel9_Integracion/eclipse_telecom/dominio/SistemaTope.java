package dominio;

public class SistemaTope extends SistemaBase {
    @Override
    protected int gbEfectivos(int acumulado) { return Math.min(acumulado, 100); }   // tope 100 GB
}
