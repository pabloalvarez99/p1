package dominio;

public class MisionFactory {
    public static Mision crear(String tipo, String nombre, int duracion, double presupuesto, String nivel) {
        return switch (tipo.toLowerCase()) {
            case "exploracion"   -> new Exploracion(nombre, duracion, presupuesto, nivel);
            case "investigacion" -> new Investigacion(nombre, duracion, presupuesto, nivel);
            case "colonizacion"  -> new Colonizacion(nombre, duracion, presupuesto, nivel);
            default -> throw new IllegalArgumentException("Tipo de mision no valido: " + tipo);
        };
    }
}
