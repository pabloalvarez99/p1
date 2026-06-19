/*
 * Nivel 8 — Ejercicio 67: Visitor (exportar documentos heterogeneos)
 *
 * ENUNCIADO:
 *   Jerarquia Documento (Factura/Carta/Memo). Sin tocar las clases ni usar
 *   instanceof, un ExportarVisitor produce una representacion en texto distinta
 *   por tipo. Double dispatch: doc.aceptar(v) -> v.visitar(this).
 *
 * SALIDA ESPERADA:
 *   [FACTURA] total $15000.0
 *   [CARTA] Hola equipo
 *   [MEMO] Reunion 9am
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio67_Visitor_Documentos.java && java Ejercicio67_Visitor_Documentos
 */
public class Ejercicio67_Visitor_Documentos {
    public static void main(String[] args) {
        Documento[] docs = {
            new DocFactura(15000),
            new DocCarta("Hola equipo"),
            new DocMemo("Reunion 9am")
        };
        ExportarVisitor exportar = new ExportarVisitor();
        aplicar(docs, exportar);
        System.out.print(exportar.getSalida());
    }

    private static void aplicar(Documento[] docs, VisitorDocumento v) {
        for (Documento d : docs) {
            d.aceptar(v);
        }
    }
}

interface VisitorDocumento {
    void visitar(DocFactura f);
    void visitar(DocCarta c);
    void visitar(DocMemo m);
}

abstract class Documento {
    public abstract void aceptar(VisitorDocumento v);
}

class DocFactura extends Documento {
    private double monto;
    public DocFactura(double monto) { this.monto = monto; }
    public double getMonto() { return monto; }
    @Override public void aceptar(VisitorDocumento v) { v.visitar(this); }
}

class DocCarta extends Documento {
    private String texto;
    public DocCarta(String texto) { this.texto = texto; }
    public String getTexto() { return texto; }
    @Override public void aceptar(VisitorDocumento v) { v.visitar(this); }
}

class DocMemo extends Documento {
    private String texto;
    public DocMemo(String texto) { this.texto = texto; }
    public String getTexto() { return texto; }
    @Override public void aceptar(VisitorDocumento v) { v.visitar(this); }
}

class ExportarVisitor implements VisitorDocumento {
    private String salida = "";
    @Override public void visitar(DocFactura f) { salida += "[FACTURA] total $" + f.getMonto() + "\n"; }
    @Override public void visitar(DocCarta c)   { salida += "[CARTA] " + c.getTexto() + "\n"; }
    @Override public void visitar(DocMemo m)    { salida += "[MEMO] " + m.getTexto() + "\n"; }
    public String getSalida() { return salida; }
}
