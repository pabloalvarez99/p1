package dominio;

import logica.VisitorEstudiante;

import java.util.ArrayList;
import java.util.List;

public abstract class Estudiante {
    protected String id;
    protected String rut;
    protected String nombre;
    protected String facultad;
    protected List<Carrera> inscripciones = new ArrayList<>();

    protected Estudiante(String id, String rut, String nombre, String facultad) {
        this.id = id;
        this.rut = rut;
        this.nombre = nombre;
        this.facultad = facultad;
    }

    public String getId() { return id; }
    public String getRut() { return rut; }

    public void inscribir(Carrera c) {
        inscripciones.add(c);
        c.incInscritos();
    }

    /** Arancel base = suma de aranceles de las carreras inscritas (sin beca). */
    public int arancelBase() {
        int t = 0;
        for (Carrera c : inscripciones) t += c.getArancel();
        return t;
    }

    /** Pago final = arancel base * factor de beca (depende del tipo). */
    public double pago() {
        return arancelBase() * factorBeca();
    }

    public abstract String tipo();
    public abstract double factorBeca();
    public abstract void aceptar(VisitorEstudiante v);

    public String linea() {
        return tipo() + ": " + id + " " + rut + " " + nombre + " carreras=" + inscripciones.size() + " pago=" + pago();
    }
}
