package dominio;

import logica.VisitorPaciente;

public class Exotico extends Paciente {
    private int permisoCites;   // numero de permiso CITES

    public Exotico(String codigo, String rut, String nombre, int permisoCites) {
        super(codigo, rut, nombre);
        this.permisoCites = permisoCites;
    }

    public int getPermisoCites() { return permisoCites; }

    @Override public String tipo() { return "EXOTICO"; }
    @Override public void aceptar(VisitorPaciente v) { v.visitar(this); }
}
