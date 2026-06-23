package dominio;

import logica.ISistema;

/**
 * Factory que instancia el tipo de Sistema (Factory a nivel de sistema completo).
 * @param tipo 0 = Sistema "normal", 1 = Sistema "alternativo".
 */
public class SistemaFactory {
    public static ISistema getSistema(int tipo) {
        return switch (tipo) {
            case 0 -> new SistemaNormal();
            case 1 -> new SistemaAlternativo();
            default -> throw new IllegalArgumentException("Tipo de sistema no valido: " + tipo);
        };
    }
}
