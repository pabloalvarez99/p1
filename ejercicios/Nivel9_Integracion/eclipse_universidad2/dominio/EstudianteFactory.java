package dominio;

// id,rut,nombre,tipo,facultad
public class EstudianteFactory {
    public static Estudiante crear(String[] p) {
        String id = p[0], rut = p[1], nombre = p[2], tipo = p[3], facultad = p[4];
        return switch (tipo.toLowerCase()) {
            case "pregrado"    -> new Pregrado(id, rut, nombre, facultad);
            case "postgrado"   -> new Postgrado(id, rut, nombre, facultad);
            case "intercambio" -> new Intercambio(id, rut, nombre, facultad);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
