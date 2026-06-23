package logica;

import dominio.Dinosaurio;

public interface ISistema {
    void agregar(Dinosaurio d);
    void aplicar(VisitorDinosaurio v);   // recorre la lista una vez (sin ciclos anidados)
}
