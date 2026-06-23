package dominio;

/**
 * Crea el tipo correcto de vehiculo. Formato:
 * rut,nombre,patente,tipo,modelo,caracteristica_extra
 */
public class VehiculoFactory {
    public static Vehiculo crear(String[] p) {
        String rut = p[0], nombre = p[1], patente = p[2], tipo = p[3], modelo = p[4], extra = p[5];
        return switch (tipo.toLowerCase()) {
            case "auto"   -> new Auto(rut, nombre, patente, modelo, Integer.parseInt(extra));
            case "camion" -> new Camion(rut, nombre, patente, modelo, Double.parseDouble(extra));
            case "moto"   -> new Moto(rut, nombre, patente, modelo, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
