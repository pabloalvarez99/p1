package dominio;

// codigo,nombre,arancel
public class CarreraFactory {
    public static Carrera crear(String[] p) {
        return new Carrera(p[0], p[1], Integer.parseInt(p[2]));
    }
}
