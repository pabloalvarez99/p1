package dominio;

import logica.ISistema;

public class SistemaFactory {
    public static ISistema getSistema(int tipo) {
        return switch (tipo) {
            case 0 -> new SistemaNormal();
            case 1 -> new SistemaClasificatorio();
            default -> throw new IllegalArgumentException("Tipo de sistema no valido: " + tipo);
        };
    }
}
