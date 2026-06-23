package dominio;

// codigo,rut,nombre,tipo,extra
public class PacienteFactory {
    public static Paciente crear(String[] p) {
        String codigo = p[0], rut = p[1], nombre = p[2], tipo = p[3], extra = p[4];
        return switch (tipo.toLowerCase()) {
            case "perro"   -> new Perro(codigo, rut, nombre, Integer.parseInt(extra));
            case "gato"    -> new Gato(codigo, rut, nombre, Integer.parseInt(extra));
            case "exotico" -> new Exotico(codigo, rut, nombre, Integer.parseInt(extra));
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
