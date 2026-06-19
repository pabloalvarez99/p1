/*
 * Nivel 0 — Demo 3: static + arreglo fijo de objetos
 *
 * CONCEPTO: un atributo static pertenece a la CLASE, no al objeto (se comparte
 *   entre todas las instancias). Útil para contadores/IDs. Un arreglo fijo
 *   guarda varios objetos.
 *
 * SALIDA ESPERADA:
 *   #1 Lapiz
 *   #2 Goma
 *   #3 Regla
 *   Total productos creados: 3
 *
 * COMPILAR/CORRER:
 *   javac Demo3_StaticArreglo.java && java Demo3_StaticArreglo
 */
public class Demo3_StaticArreglo {
    public static void main(String[] args) {
        Producto[] inventario = new Producto[3];   // arreglo fijo
        inventario[0] = new Producto("Lapiz");
        inventario[1] = new Producto("Goma");
        inventario[2] = new Producto("Regla");
        for (Producto p : inventario) {
            System.out.println(p);
        }
        System.out.println("Total productos creados: " + Producto.getTotal());  // static via clase
    }
}

class Producto {
    private static int total = 0;   // compartido por TODOS los Producto
    private int id;
    private String nombre;

    public Producto(String nombre) {
        this.nombre = nombre;
        total++;            // cada nacimiento incrementa el contador de clase
        this.id = total;
    }

    public static int getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "#" + id + " " + nombre;
    }
}
