package dominio;

public class SistemaPromocion extends SistemaBase {
    @Override
    protected int gbEfectivos(int acumulado) { return acumulado / 2; }   // promo: paga la mitad de GB
}
