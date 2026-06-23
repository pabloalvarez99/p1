package dominio;

import logica.ISistema;
import logica.VisitorVehiculo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implementación común del sistema. Lo único que cambia entre Normal y
 * Alternativo es cómo se ajustan los minutos: método {@link #minutosEfectivos(int)}
 * (Template Method). Operaciones documentadas con javadoc según pide la rúbrica.
 */
public abstract class SistemaBase implements ISistema {
    private List<Vehiculo> vehiculos = new ArrayList<>();
    private Set<String> ruts = new HashSet<>();   // un dueño = un vehiculo

    /**
     * Registra el vehículo si su dueño (rut) no tenía vehículo aún; si no, lo omite.
     * @param v vehículo a registrar
     */
    @Override
    public void agregar(Vehiculo v) {
        if (ruts.contains(v.getRut())) return;
        vehiculos.add(v);
        ruts.add(v.getRut());
    }

    /**
     * Suma minutos a la patente indicada (acumula si se repite).
     * @param patente patente buscada
     * @param minutos minutos a sumar
     */
    @Override
    public void acumularTiempo(String patente, int minutos) {
        Vehiculo v = buscarPorPatente(patente);
        if (v != null) v.addMinutos(minutos);
    }

    /**
     * Búsqueda lineal de un vehículo por patente (extraída para no anidar ciclos).
     * @param patente patente buscada
     * @return el vehículo, o null si no existe
     */
    private Vehiculo buscarPorPatente(String patente) {
        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equals(patente)) return v;
        }
        return null;
    }

    /**
     * Fija en cada vehículo sus minutos efectivos según la política del sistema.
     */
    @Override
    public void aplicarPolitica() {
        for (Vehiculo v : vehiculos) {
            v.setMinutos(minutosEfectivos(v.getMinutos()));
        }
    }

    /**
     * Política de minutos del sistema concreto (Template Method).
     * @param acumulado minutos acumulados del vehículo
     * @return minutos a considerar en los cálculos
     */
    protected abstract int minutosEfectivos(int acumulado);

    /**
     * Aplica el visitor a cada vehículo (un solo recorrido).
     * @param v visitor a aplicar
     */
    @Override
    public void aplicar(VisitorVehiculo v) {
        for (Vehiculo veh : vehiculos) veh.aceptar(v);
    }

    /**
     * @return la lista de vehículos registrados
     */
    @Override
    public List<Vehiculo> getVehiculos() { return vehiculos; }
}
