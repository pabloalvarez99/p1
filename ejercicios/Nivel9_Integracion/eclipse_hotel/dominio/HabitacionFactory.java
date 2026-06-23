package dominio;

public class HabitacionFactory {
    // spec: "S"  o  "C,4"
    public static Habitacion crear(String spec) {
        String[] p = spec.split(",");
        return switch (p[0].toUpperCase()) {
            case "S" -> new Simple();
            case "C" -> new Compartida(Integer.parseInt(p[1]));
            default -> throw new IllegalArgumentException("Habitacion no valida: " + spec);
        };
    }
}
