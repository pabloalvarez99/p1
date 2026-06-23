package dominio;

import logica.VisitorCuenta;

public abstract class Cuenta {
    protected String titular;
    protected double saldo;

    protected Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public abstract String tipo();
    public abstract void aceptar(VisitorCuenta v);

    @Override
    public String toString() {
        return tipo() + " | " + titular + " | $" + saldo;
    }
}
