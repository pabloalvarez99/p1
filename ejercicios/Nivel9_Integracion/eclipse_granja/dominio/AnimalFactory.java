package dominio;

// codigo,rut,nombre,tipo,extra
public class AnimalFactory {
    public static Animal crear(String[] p) {
        String codigo = p[0], rut = p[1], nombre = p[2], tipo = p[3], extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "vaca"    -> new Vaca(codigo, rut, nombre, extra);
            case "gallina" -> new Gallina(codigo, rut, nombre, Integer.parseInt(extra));
            case "oveja"   -> new Oveja(codigo, rut, nombre, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
