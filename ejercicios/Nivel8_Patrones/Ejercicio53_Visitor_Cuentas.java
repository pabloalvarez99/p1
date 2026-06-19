/*
 * Nivel 8 — Ejercicio 53: Visitor (double dispatch sobre jerarquia Cuenta)
 *
 * ENUNCIADO:
 *   Agregar operaciones nuevas a una jerarquia de cuentas SIN modificar las
 *   clases ni usar instanceof. Interfaz VisitorCuenta con visitar(...) por
 *   tipo concreto. Cada cuenta implementa aceptar(v) -> v.visitar(this).
 *   Dos visitors: AplicarComision (resta segun tipo) y SumarSaldos (acumula).
 *
 * SALIDA ESPERADA:
 *   Ana | $900.0
 *   Beto | $1700.0
 *   ACME | $3500.0
 *   Saldo total tras comision: $6100.0
 *
 * CLAVE (double dispatch):
 *   1er dispatch: c.aceptar(v)        -> elige por tipo de la cuenta
 *   2do dispatch: v.visitar(this)     -> 'this' fija el overload correcto
 *   => el padre NUNCA pregunta "de que tipo eres" (sin instanceof).
 *
 * IDIOMA DEL CURSO (verificado): metodos 'visitar' sobrecargados por concreta.
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio53_Visitor_Cuentas.java && java Ejercicio53_Visitor_Cuentas
 */
public class Ejercicio53_Visitor_Cuentas {
    public static void main(String[] args) {
        CuentaV[] cuentas = {
            new CuentaAhorroV("Ana", 1000),
            new CuentaCorrienteV("Beto", 2000),
            new CuentaEmpresarialV("ACME", 5000)
        };

        aplicar(cuentas, new AplicarComisionVisitor());   // 1a operacion

        SumarSaldosVisitor suma = new SumarSaldosVisitor();
        aplicar(cuentas, suma);                            // 2a operacion (misma jerarquia)

        for (CuentaV c : cuentas) {
            System.out.println(c);
        }
        System.out.println("Saldo total tras comision: $" + suma.getTotal());
    }

    private static void aplicar(CuentaV[] cuentas, VisitorCuenta v) {  // sin loop anidado
        for (CuentaV c : cuentas) {
            c.aceptar(v);
        }
    }
}

interface VisitorCuenta {
    void visitar(CuentaAhorroV c);
    void visitar(CuentaCorrienteV c);
    void visitar(CuentaEmpresarialV c);
}

abstract class CuentaV {
    protected String titular;
    protected double saldo;

    protected CuentaV(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public abstract void aceptar(VisitorCuenta v);   // 1er dispatch

    @Override
    public String toString() {
        return titular + " | $" + saldo;
    }
}

class CuentaAhorroV extends CuentaV {
    public CuentaAhorroV(String titular, double saldo) { super(titular, saldo); }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }   // this = CuentaAhorroV
}

class CuentaCorrienteV extends CuentaV {
    public CuentaCorrienteV(String titular, double saldo) { super(titular, saldo); }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}

class CuentaEmpresarialV extends CuentaV {
    public CuentaEmpresarialV(String titular, double saldo) { super(titular, saldo); }
    @Override public void aceptar(VisitorCuenta v) { v.visitar(this); }
}

class AplicarComisionVisitor implements VisitorCuenta {
    @Override public void visitar(CuentaAhorroV c)      { c.setSaldo(c.getSaldo() - 100); }
    @Override public void visitar(CuentaCorrienteV c)   { c.setSaldo(c.getSaldo() - 300); }
    @Override public void visitar(CuentaEmpresarialV c) { c.setSaldo(c.getSaldo() - 1500); }
}

class SumarSaldosVisitor implements VisitorCuenta {
    private double total = 0;
    @Override public void visitar(CuentaAhorroV c)      { total += c.getSaldo(); }
    @Override public void visitar(CuentaCorrienteV c)   { total += c.getSaldo(); }
    @Override public void visitar(CuentaEmpresarialV c) { total += c.getSaldo(); }
    public double getTotal() { return total; }
}
