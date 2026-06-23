package dominio;

// codigo,rut,nombre,tipo,extra
public class PlanFactory {
    public static Plan crear(String[] p) {
        String codigo = p[0], rut = p[1], nombre = p[2], tipo = p[3], extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "movil"   -> new Movil(codigo, rut, nombre, Integer.parseInt(extra));
            case "fibra"   -> new Fibra(codigo, rut, nombre, Integer.parseInt(extra));
            case "prepago" -> new Prepago(codigo, rut, nombre, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
