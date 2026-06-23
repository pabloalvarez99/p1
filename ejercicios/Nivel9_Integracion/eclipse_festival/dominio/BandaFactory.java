package dominio;

// id,rutManager,nombreManager,tipo,extra
public class BandaFactory {
    public static Banda crear(String[] p) {
        String id = p[0], rut = p[1], nombre = p[2], tipo = p[3], extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "rock"        -> new Rock(id, rut, nombre, Integer.parseInt(extra));
            case "jazz"        -> new Jazz(id, rut, nombre, Integer.parseInt(extra));
            case "electronica" -> new Electronica(id, rut, nombre, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
