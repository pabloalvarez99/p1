package dominio;

import logica.ISistema;
import logica.VisitorVehiculo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implementacion comun. Lo unico que cambia entre Normal y Alternativo es como se
 * ajustan los minutos -> metodo abstracto minutosEfectivos (Template Method).
 */
public abstract class SistemaBase implements ISistema {
    private List<Vehiculo> vehiculos = new ArrayList<>();
    private Set<String> ruts = new HashSet<>();   // un dueño = un vehiculo

    @Override
    public void agregar(Vehiculo v) {
        if (ruts.contains(v.getRut())) return;    // dueño ya tiene vehiculo -> omitir
        vehiculos.add(v);
        ruts.add(v.getRut());
    }

    @Override
    public void acumularTiempo(String patente, int minutos) {
        Vehiculo v = buscarPorPatente(patente);
        if (v != null) v.addMinutos(minutos);     // acumula si se repite
    }

    private Vehiculo buscarPorPatente(String patente) {   // extraido -> sin ciclos anidados
        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equals(patente)) return v;
        }
        return null;
    }

    @Override
    public void aplicarPolitica() {
        for (Vehiculo v : vehiculos) {
            v.setMinutos(minutosEfectivos(v.getMinutos()));
        }
    }

    protected abstract int minutosEfectivos(int acumulado);

    @Override
    public void aplicar(VisitorVehiculo v) {
        for (Vehiculo veh : vehiculos) veh.aceptar(v);
    }

    @Override
    public List<Vehiculo> getVehiculos() { return vehiculos; }
}
