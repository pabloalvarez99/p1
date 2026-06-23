package dominio;

public class CuentaFactory {
    public static Cuenta crear(String tipo, String titular, double saldo) {
        return switch (tipo.toLowerCase()) {
            case "ahorro"      -> new CuentaAhorro(titular, saldo);
            case "corriente"   -> new CuentaCorriente(titular, saldo);
            case "empresarial" -> new CuentaEmpresarial(titular, saldo);
            default -> throw new IllegalArgumentException("Tipo no valido: " + tipo);
        };
    }
}
