package dominio;

// codigo,rut,nombre,tipo,extra
public class JugadorFactory {
    public static Jugador crear(String[] p) {
        String codigo = p[0], rut = p[1], nombre = p[2], tipo = p[3], extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "fps"        -> new Fps(codigo, rut, nombre, Integer.parseInt(extra));
            case "moba"       -> new Moba(codigo, rut, nombre, Integer.parseInt(extra));
            case "estrategia" -> new Estrategia(codigo, rut, nombre, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
