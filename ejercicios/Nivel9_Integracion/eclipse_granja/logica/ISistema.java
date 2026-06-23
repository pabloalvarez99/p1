package logica;

import dominio.Animal;
import java.util.List;

public interface ISistema {
    void agregar(Animal a);
    void acumularProduccion(String codigo, int unidades);
    void aplicarPolitica();
    void aplicar(VisitorAnimal v);
    List<Animal> getAnimales();
}
