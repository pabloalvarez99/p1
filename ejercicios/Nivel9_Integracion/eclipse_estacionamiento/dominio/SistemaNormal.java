package dominio;

public class SistemaNormal extends SistemaBase {
    @Override
    protected int minutosEfectivos(int acumulado) {
        return acumulado;   // cuenta todos los minutos
    }
}
