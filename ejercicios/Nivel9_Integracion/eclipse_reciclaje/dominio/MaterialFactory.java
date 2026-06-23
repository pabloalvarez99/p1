package dominio;

// codigo,rut,nombre,tipo,extra
public class MaterialFactory {
    public static Material crear(String[] p) {
        String codigo = p[0], rut = p[1], nombre = p[2], tipo = p[3], extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "papel"    -> new Papel(codigo, rut, nombre, Integer.parseInt(extra));
            case "vidrio"   -> new Vidrio(codigo, rut, nombre, extra);
            case "plastico" -> new Plastico(codigo, rut, nombre, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
