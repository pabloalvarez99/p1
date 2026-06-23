package dominio;

import java.util.ArrayList;
import java.util.List;

public abstract class Habitacion {
    protected int capacidad;
    protected List<Pasajero> ocupantes = new ArrayList<>();
    protected boolean exclusiva = false;   // un premium la dejo para si solo

    protected Habitacion(int capacidad) { this.capacidad = capacidad; }

    public boolean estaVacia() { return ocupantes.isEmpty(); }
    public boolean tieneEspacio() { return !exclusiva && ocupantes.size() < capacidad; }
    public void agregar(Pasajero p) { ocupantes.add(p); }
    public void hacerExclusiva() { exclusiva = true; }
    public List<Pasajero> getOcupantes() { return ocupantes; }

    public abstract String etiqueta();   // encabezado para imprimir
}
