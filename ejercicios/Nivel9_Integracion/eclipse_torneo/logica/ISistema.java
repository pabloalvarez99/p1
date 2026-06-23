package logica;

import dominio.Jugador;
import java.util.List;

public interface ISistema {
    void agregar(Jugador j);
    void acumularPartidas(String codigo, int n);
    void aplicarPolitica();
    void aplicar(VisitorJugador v);
    List<Jugador> getJugadores();
    List<Jugador> ranking();   // por premio desc, seleccion directa
}
