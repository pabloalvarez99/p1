package logica;

import dominio.Vehiculo;
import java.util.List;

/**
 * Contrato del sistema de estacionamiento. La rúbrica exige documentar las
 * operaciones del Sistema con javadoc; este es el modelo.
 */
public interface ISistema {

    /**
     * Registra un vehículo. Si el dueño (rut) ya tiene un vehículo, se omite
     * (regla "un dueño = un vehículo").
     * @param v vehículo a registrar
     */
    void agregar(Vehiculo v);

    /**
     * Acumula minutos de estacionamiento a la patente indicada. Si la patente
     * aparece varias veces, los minutos se suman.
     * @param patente patente del vehículo
     * @param minutos minutos a sumar
     */
    void acumularTiempo(String patente, int minutos);

    /**
     * Ajusta los minutos de cada vehículo según la política del sistema
     * (Normal: sin cambios; Alternativo: minutos &lt; 10 cuentan como 0).
     */
    void aplicarPolitica();

    /**
     * Recorre todos los vehículos una vez aplicándoles el visitor.
     * @param v visitor a aplicar
     */
    void aplicar(VisitorVehiculo v);

    /**
     * @return la lista de vehículos registrados (para listar desde la App)
     */
    List<Vehiculo> getVehiculos();
}
