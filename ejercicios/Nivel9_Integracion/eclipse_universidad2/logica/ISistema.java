package logica;

import dominio.Estudiante;
import dominio.Carrera;
import java.util.List;

public interface ISistema {
    void agregarCarrera(Carrera c);
    void agregarEstudiante(Estudiante e);   // omite si el rut ya existe
    void inscribir(String rutEstudiante, String codigoCarrera);   // cruza 2 jerarquias
    void aplicar(VisitorEstudiante v);
    List<Estudiante> getEstudiantes();
    List<Carrera> getCarreras();
}
