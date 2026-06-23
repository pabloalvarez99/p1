package dominio;

import logica.VisitorLibro;

/**
 * Arma un catalogo en texto distinto por tipo (marca [F]/[D]/[A]).
 */
public class CatalogoVisitor implements VisitorLibro {
    private String texto = "";
    @Override public void visitar(Fisico f)     { texto += "[F] " + f.getTitulo() + "\n"; }
    @Override public void visitar(Digital d)    { texto += "[D] " + d.getTitulo() + "\n"; }
    @Override public void visitar(Audiolibro a) { texto += "[A] " + a.getTitulo() + "\n"; }
    public String getTexto() { return texto; }
}
