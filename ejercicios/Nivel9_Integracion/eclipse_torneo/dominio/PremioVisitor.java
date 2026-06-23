package dominio;

import logica.VisitorJugador;

/**
 * Calcula el premio por tipo y lo GUARDA en cada jugador (visitor que muta).
 * Fps: 500*partidas (+bonus 1000 si precision>=1400); Moba: 400*partidas;
 * Estrategia: 600*partidas. Acumula total + total FPS. Sin instanceof.
 */
public class PremioVisitor implements VisitorJugador {
    private double total = 0;
    private double totalFps = 0;

    @Override public void visitar(Fps f) {
        double p = 500.0 * f.getPartidas();
        if (f.getPrecision() >= 1400) p += 1000;
        f.setPremio(p);
        total += p;
        totalFps += p;
    }

    @Override public void visitar(Moba m) {
        double p = 400.0 * m.getPartidas();
        m.setPremio(p);
        total += p;
    }

    @Override public void visitar(Estrategia e) {
        double p = 600.0 * e.getPartidas();
        e.setPremio(p);
        total += p;
    }

    public double getTotal() { return total; }
    public double getTotalFps() { return totalFps; }
}
