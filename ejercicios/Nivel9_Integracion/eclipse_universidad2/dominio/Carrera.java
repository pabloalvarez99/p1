package dominio;

public class Carrera {
    private String codigo;
    private String nombre;
    private int arancel;
    private int inscritos = 0;

    public Carrera(String codigo, String nombre, int arancel) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.arancel = arancel;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getArancel() { return arancel; }
    public int getInscritos() { return inscritos; }
    public void incInscritos() { inscritos++; }
}
