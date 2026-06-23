package dominio;

/**
 * Atributos diferenciales OPCIONALES (1 o 2 segun el tipo): se leen del final del split.
 * Layout: Tipo,Calle,Numero,Comuna,Avaluo,Attr1,[Attr2]
 */
public class BienRaizFactory {
    public static BienRaiz crear(String[] p) {
        String tipo = p[0];
        String calle = p[1];
        String numero = p[2];
        String comuna = p[3];
        double avaluo = Double.parseDouble(p[4]);
        return switch (tipo.toLowerCase()) {
            case "casaindependiente" -> new CasaIndependiente(calle, numero, comuna, avaluo, Double.parseDouble(p[5]));
            case "casacondominio"    -> new CasaCondominio(calle, numero, comuna, avaluo, p[5], Double.parseDouble(p[6]));
            case "casausocomercial"  -> new CasaUsoComercial(calle, numero, comuna, avaluo, p[5]);
            case "departamento"      -> new Departamento(calle, numero, comuna, avaluo, Integer.parseInt(p[5]), p[6]);
            case "espaciocomercial"  -> new EspacioComercial(calle, numero, comuna, avaluo, p[5], p[6]);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
