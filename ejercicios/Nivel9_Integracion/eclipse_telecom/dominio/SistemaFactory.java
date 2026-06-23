package dominio;

import logica.ISistema;

/**
 * Factory de Sistemas con TRES variantes (el examen real tenia 2).
 * 0 = Normal, 1 = Tope (max 100 GB), 2 = Promocion (paga la mitad de GB).
 */
public class SistemaFactory {
    public static ISistema getSistema(int tipo) {
        return switch (tipo) {
            case 0 -> new SistemaNormal();
            case 1 -> new SistemaTope();
            case 2 -> new SistemaPromocion();
            default -> throw new IllegalArgumentException("Tipo de sistema no valido: " + tipo);
        };
    }
}
