package dominio;

import logica.VisitorPaciente;

public abstract class Paciente {
    protected String codigo;
    protected String rutDueno;
    protected String nombreDueno;
    protected int consultas = 0;

    protected Paciente(String codigo, String rutDueno, String nombreDueno) {
        this.codigo = codigo;
        this.rutDueno = rutDueno;
        this.nombreDueno = nombreDueno;
    }

    public String getCodigo() { return codigo; }
    public String getRutDueno() { return rutDueno; }
    public int getConsultas() { return consultas; }
    public void addConsultas(int n) { this.consultas += n; }

    public abstract String tipo();
    public abstract void aceptar(VisitorPaciente v);

    public String linea() {
        return tipo() + ": " + codigo + " " + rutDueno + " " + nombreDueno + " " + consultas + " consultas";
    }
}
