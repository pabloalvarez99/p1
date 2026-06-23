package dominio;

public class DinosaurioFactory {
    public static Dinosaurio crear(int id, String especie, double peso, double altura,
                                   double velocidad, String region, String extra) {
        return switch (especie.toLowerCase()) {
            case "tiranosaurio"  -> new Tiranosaurio(id, peso, altura, velocidad, region, Integer.parseInt(extra));
            case "triceratops"   -> new Triceratops(id, peso, altura, velocidad, region, extra);
            case "velociraptor"  -> new Velociraptor(id, peso, altura, velocidad, region, Double.parseDouble(extra));
            case "brachiosaurus" -> new Brachiosaurus(id, peso, altura, velocidad, region, Double.parseDouble(extra));
            default -> throw new IllegalArgumentException("Especie no valida: " + especie);
        };
    }
}
