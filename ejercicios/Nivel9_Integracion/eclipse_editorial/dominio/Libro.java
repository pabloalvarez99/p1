package dominio;

public class Libro {
    private String isbn;
    private String titulo;
    private int ventas;
    private String codigoAutor;

    public Libro(String isbn, String titulo, int ventas, String codigoAutor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.ventas = ventas;
        this.codigoAutor = codigoAutor;
    }

    public int getVentas() { return ventas; }
    public String getCodigoAutor() { return codigoAutor; }
}
