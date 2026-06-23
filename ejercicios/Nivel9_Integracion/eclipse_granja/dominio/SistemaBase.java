package dominio;

import logica.ISistema;
import logica.VisitorAnimal;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class SistemaBase implements ISistema {
    private List<Animal> animales = new ArrayList<>();
    private Set<String> duenos = new HashSet<>();   // un dueño = un animal

    @Override public void agregar(Animal a) {
        if (duenos.contains(a.getRutDueno())) return;
        animales.add(a);
        duenos.add(a.getRutDueno());
    }

    @Override public void acumularProduccion(String codigo, int unidades) {
        Animal a = buscarPorCodigo(codigo);
        if (a != null) a.addProduccion(unidades);
    }

    private Animal buscarPorCodigo(String codigo) {
        for (Animal a : animales) if (a.getCodigo().equals(codigo)) return a;
        return null;
    }

    @Override public void aplicarPolitica() {
        for (Animal a : animales) a.setProduccion(produccionEfectiva(a.getProduccion()));
    }

    protected abstract int produccionEfectiva(int acumulado);

    @Override public void aplicar(VisitorAnimal v) {
        for (Animal a : animales) a.aceptar(v);
    }

    @Override public List<Animal> getAnimales() { return animales; }
}
