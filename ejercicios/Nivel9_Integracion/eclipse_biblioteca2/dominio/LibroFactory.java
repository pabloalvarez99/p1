package dominio;

// codigo,tipo,titulo,copias
public class LibroFactory {
    public static Libro crear(String[] p) {
        String codigo = p[0], tipo = p[1], titulo = p[2];
        int copias = Integer.parseInt(p[3]);
        return switch (tipo.toLowerCase()) {
            case "fisico"     -> new Fisico(codigo, titulo, copias);
            case "digital"    -> new Digital(codigo, titulo, copias);
            case "audiolibro" -> new Audiolibro(codigo, titulo, copias);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
