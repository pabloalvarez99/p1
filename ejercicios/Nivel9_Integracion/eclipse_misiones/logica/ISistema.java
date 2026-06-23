package logica;

import dominio.Mision;

public interface ISistema {
    void agregar(Mision m);
    void planificarTodas();
    String estadisticas();
    double presupuestoTotal();
}
