package logica;

import dominio.Vehiculo;
import java.util.List;

public interface ISistema {
    void agregar(Vehiculo v);                  // omite si el dueño (rut) ya tiene vehiculo
    void acumularTiempo(String patente, int minutos);
    void aplicarPolitica();                    // ajusta minutos segun el tipo de sistema
    void aplicar(VisitorVehiculo v);           // recorre 1 vez
    List<Vehiculo> getVehiculos();
}
