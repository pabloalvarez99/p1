package dominio;

import logica.VisitorPaciente;

public class Gato extends Paciente {
    private int vidas;

    public Gato(String codigo, String rut, String nombre, int vidas) {
        super(codigo, rut, nombre);
        this.vidas = vidas;
    }

    public int getVidas() { return vidas; }

    @Override public String tipo() { return "GATO"; }
    @Override public void aceptar(VisitorPaciente v) { v.visitar(this); }
}
