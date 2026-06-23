package dominio;

import logica.VisitorMaterial;

import java.util.ArrayList;
import java.util.List;

public class CodigoLargoVisitor implements VisitorMaterial {
    private int maxLargo = -1;
    private List<String> codigos = new ArrayList<>();

    @Override public void visitar(Papel p)    { considerar(p.getCodigo()); }
    @Override public void visitar(Vidrio v)   { considerar(v.getCodigo()); }
    @Override public void visitar(Plastico p) { considerar(p.getCodigo()); }

    private void considerar(String codigo) {
        int largo = codigo.length();
        if (largo > maxLargo) {
            maxLargo = largo;
            codigos.clear();
            codigos.add(codigo);
        } else if (largo == maxLargo) {
            codigos.add(codigo);
        }
    }

    public List<String> getCodigos() { return codigos; }
}
