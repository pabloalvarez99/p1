package dominio;

import java.util.ArrayList;
import java.util.List;

/**
 * El Sistema es un SINGLETON (como pide el enunciado). Guarda habitaciones,
 * lista de espera y precio. NO imprime (eso es de la App): solo calcula y expone.
 */
public class SistemaHotel {
    private static SistemaHotel instancia;

    private List<Habitacion> habitaciones = new ArrayList<>();
    private List<Pasajero> espera = new ArrayList<>();
    private int precioPorPersona = 0;

    private SistemaHotel() { }

    public static SistemaHotel getInstance() {
        if (instancia == null) instancia = new SistemaHotel();
        return instancia;
    }

    public void agregarHabitacion(Habitacion h) { habitaciones.add(h); }
    public void setPrecio(int precio) { precioPorPersona = precio; }

    // procesa UN pasajero: lo aloja en la primera habitacion compatible o lo manda a espera
    public void alojar(Pasajero p) {
        Habitacion h = buscarHabitacion(p);
        if (h != null) p.alojarEn(h);
        else espera.add(p);
    }

    private Habitacion buscarHabitacion(Pasajero p) {   // extraido -> sin ciclos anidados
        for (Habitacion h : habitaciones) {
            if (p.puedeAlojarse(h)) return h;
        }
        return null;
    }

    public int getGanancia() { return alojados() * precioPorPersona; }

    private int alojados() {
        int total = 0;
        for (Habitacion h : habitaciones) total += h.getOcupantes().size();
        return total;
    }

    public List<Habitacion> getHabitaciones() { return habitaciones; }
    public List<Pasajero> getListaEspera() { return espera; }
}
