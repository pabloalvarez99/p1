package dominio;

public class PasajeroFactory {
    // token: "PREMIUM:ximena"  o  "NORMAL:pedro"
    public static Pasajero crear(String token) {
        String[] p = token.split(":");
        return switch (p[0].toUpperCase()) {
            case "PREMIUM" -> new Premium(p[1]);
            case "NORMAL"  -> new Normal(p[1]);
            default -> throw new IllegalArgumentException("Categoria no valida: " + token);
        };
    }
}
