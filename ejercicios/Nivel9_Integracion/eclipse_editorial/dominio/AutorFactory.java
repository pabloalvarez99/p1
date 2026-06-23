package dominio;

// codigo,rut,nombre,tipo,extra
public class AutorFactory {
    public static Autor crear(String[] p) {
        String codigo = p[0], rut = p[1], nombre = p[2], tipo = p[3], extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "novelista" -> new Novelista(codigo, rut, nombre, Integer.parseInt(extra));
            case "tecnico"   -> new Tecnico(codigo, rut, nombre, extra);
            case "poeta"     -> new Poeta(codigo, rut, nombre, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
