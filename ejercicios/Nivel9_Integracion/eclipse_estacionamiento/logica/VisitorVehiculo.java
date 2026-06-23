package logica;

import dominio.Auto;
import dominio.Camion;
import dominio.Moto;

public interface VisitorVehiculo {
    void visitar(Auto a);
    void visitar(Camion c);
    void visitar(Moto m);
}
