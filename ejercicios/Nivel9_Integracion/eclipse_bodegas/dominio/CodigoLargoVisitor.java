package dominio;

import logica.VisitorPaquete;

import java.util.ArrayList;
import java.util.List;

public class CodigoLargoVisitor implements VisitorPaquete {
    private int maxLargo = -1;
    private List<String> codigos = new ArrayList<>();

    @Override public void visitar(Fragil f)      { considerar(f.getCodigo()); }
    @Override public void visitar(Refrigerado r) { considerar(r.getCodigo()); }
    @Override public void visitar(Estandar e)    { considerar(e.getCodigo()); }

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
