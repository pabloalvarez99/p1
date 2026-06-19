/*
 * Nivel 8 — Ejercicio 51: Factory (crear cuentas por tipo desde String)
 *
 * ENUNCIADO:
 *   Jerarquia Cuenta (abstracta) con CuentaAhorro/Corriente/Empresarial.
 *   CuentaFactory.crear(tipo,...) decide la concreta segun un String (switch
 *   expression + default que lanza excepcion). Simular lectura de archivo
 *   "tipo;titular;saldo" y construir cada cuenta. Sin loops anidados.
 *
 * SALIDA ESPERADA:
 *   Ahorro | Ana | $1000.0
 *   Corriente | Beto | $2000.0
 *   Empresarial | ACME | $5000.0
 *
 * IDIOMA DEL CURSO (verificado): switch expr con '->' + default -> throw.
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio51_Factory_Cuentas.java && java Ejercicio51_Factory_Cuentas
 */
public class Ejercicio51_Factory_Cuentas {
    public static void main(String[] args) {
        String[] lineas = { "ahorro;Ana;1000", "corriente;Beto;2000", "empresarial;ACME;5000" };
        Cuenta[] cuentas = new Cuenta[lineas.length];
        int n = 0;
        for (String linea : lineas) {
            cuentas[n] = crearDesdeLinea(linea);   // metodo extraido -> sin loop anidado
            n++;
        }
        for (Cuenta c : cuentas) {
            System.out.println(c);
        }
    }

    private static Cuenta crearDesdeLinea(String linea) {
        String[] p = linea.split(";");
        return CuentaFactory.crear(p[0], p[1], Double.parseDouble(p[2]));
    }
}

class CuentaFactory {
    public static Cuenta crear(String tipo, String titular, double saldo) {
        return switch (tipo.toLowerCase()) {
            case "ahorro"      -> new CuentaAhorro(titular, saldo);
            case "corriente"   -> new CuentaCorriente(titular, saldo);
            case "empresarial" -> new CuentaEmpresarial(titular, saldo);
            default -> throw new IllegalArgumentException("Tipo de cuenta no valido: " + tipo);
        };
    }
}

abstract class Cuenta {
    protected String titular;
    protected double saldo;

    protected Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public abstract String tipo();              // cada subclase "sabe" su tipo

    @Override
    public String toString() {
        return tipo() + " | " + titular + " | $" + saldo;
    }
}

class CuentaAhorro extends Cuenta {
    public CuentaAhorro(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Ahorro"; }
}

class CuentaCorriente extends Cuenta {
    public CuentaCorriente(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Corriente"; }
}

class CuentaEmpresarial extends Cuenta {
    public CuentaEmpresarial(String titular, double saldo) { super(titular, saldo); }
    @Override public String tipo() { return "Empresarial"; }
}
