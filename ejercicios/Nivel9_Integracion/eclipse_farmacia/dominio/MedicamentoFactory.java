package dominio;

// codigo,nombre,tipo,precio,extra
public class MedicamentoFactory {
    public static Medicamento crear(String[] p) {
        String codigo = p[0], nombre = p[1], tipo = p[2];
        int precio = Integer.parseInt(p[3]);
        String extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "generico"   -> new Generico(codigo, nombre, precio, extra);
            case "marca"      -> new Marca(codigo, nombre, precio, extra);
            case "controlado" -> new Controlado(codigo, nombre, precio, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
