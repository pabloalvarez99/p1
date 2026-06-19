/*
 * Nivel 8 — Ejercicio 70: Visitor sobre árbol de expresión (recursivo) — CLÁSICO
 *
 * ENUNCIADO:
 *   Árbol de expresión: Num (hoja), Suma, Mult (nodos con izq/der). Dos visitors
 *   sobre la MISMA estructura, sin tocar las clases:
 *     - EvaluarVisitor: calcula el valor.
 *     - ImprimirVisitor: arma la expresión infija con paréntesis.
 *   La recursión se logra evaluando los hijos con un sub-visitor (double dispatch
 *   en cada nodo). Sin instanceof.
 *
 * SALIDA ESPERADA (expr = (2 + 3) * 4):
 *   ((2 + 3) * 4) = 20
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio70_Visitor_Expresion.java && java Ejercicio70_Visitor_Expresion
 */
public class Ejercicio70_Visitor_Expresion {
    public static void main(String[] args) {
        Expr expr = new Mult(new Suma(new Num(2), new Num(3)), new Num(4));

        ImprimirVisitor imprimir = new ImprimirVisitor();
        expr.aceptar(imprimir);

        EvaluarVisitor evaluar = new EvaluarVisitor();
        expr.aceptar(evaluar);

        System.out.println(imprimir.getTexto() + " = " + evaluar.getResultado());
    }
}

interface VisitorExpr {
    void visitar(Num n);
    void visitar(Suma s);
    void visitar(Mult m);
}

abstract class Expr {
    public abstract void aceptar(VisitorExpr v);
}

class Num extends Expr {
    private int valor;
    public Num(int valor) { this.valor = valor; }
    public int getValor() { return valor; }
    @Override public void aceptar(VisitorExpr v) { v.visitar(this); }
}

class Suma extends Expr {
    private Expr izq, der;
    public Suma(Expr izq, Expr der) { this.izq = izq; this.der = der; }
    public Expr getIzq() { return izq; }
    public Expr getDer() { return der; }
    @Override public void aceptar(VisitorExpr v) { v.visitar(this); }
}

class Mult extends Expr {
    private Expr izq, der;
    public Mult(Expr izq, Expr der) { this.izq = izq; this.der = der; }
    public Expr getIzq() { return izq; }
    public Expr getDer() { return der; }
    @Override public void aceptar(VisitorExpr v) { v.visitar(this); }
}

class EvaluarVisitor implements VisitorExpr {
    private int resultado;
    public int getResultado() { return resultado; }

    @Override public void visitar(Num n)  { resultado = n.getValor(); }
    @Override public void visitar(Suma s) { resultado = evaluarSub(s.getIzq()) + evaluarSub(s.getDer()); }
    @Override public void visitar(Mult m) { resultado = evaluarSub(m.getIzq()) * evaluarSub(m.getDer()); }

    private int evaluarSub(Expr e) {                 // sub-visita recursiva
        EvaluarVisitor v = new EvaluarVisitor();
        e.aceptar(v);
        return v.getResultado();
    }
}

class ImprimirVisitor implements VisitorExpr {
    private String texto;
    public String getTexto() { return texto; }

    @Override public void visitar(Num n)  { texto = "" + n.getValor(); }
    @Override public void visitar(Suma s) { texto = "(" + print(s.getIzq()) + " + " + print(s.getDer()) + ")"; }
    @Override public void visitar(Mult m) { texto = "(" + print(m.getIzq()) + " * " + print(m.getDer()) + ")"; }

    private String print(Expr e) {
        ImprimirVisitor v = new ImprimirVisitor();
        e.aceptar(v);
        return v.getTexto();
    }
}
