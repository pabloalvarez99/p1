package logica;

import dominio.Paciente;
import java.util.List;

public interface ISistema {
    void agregar(Paciente p);
    void acumularConsultas(String codigo, int n);
    void aplicar(VisitorPaciente v);
    List<Paciente> getPacientes();
}
