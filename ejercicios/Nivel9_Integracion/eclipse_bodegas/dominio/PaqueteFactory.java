package dominio;

// codigo,rut,nombre,tipo,extra
public class PaqueteFactory {
    public static Paquete crear(String[] p) {
        String codigo = p[0], rut = p[1], nombre = p[2], tipo = p[3], extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "fragil"      -> new Fragil(codigo, rut, nombre, Integer.parseInt(extra));
            case "refrigerado" -> new Refrigerado(codigo, rut, nombre, Double.parseDouble(extra));
            case "estandar"    -> new Estandar(codigo, rut, nombre, Double.parseDouble(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
