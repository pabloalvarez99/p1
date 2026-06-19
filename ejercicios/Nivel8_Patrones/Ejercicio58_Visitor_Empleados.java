/*
 * Nivel 8 — Ejercicio 58: Visitor (nomina y reporte sobre jerarquia Empleado)
 *
 * ENUNCIADO:
 *   Empleados Gerente/Tecnico/Vendedor con datos propios. Sin tocar las clases:
 *   (1) CalcularSueldoVisitor suma la nomina (formula por tipo),
 *   (2) ReporteVisitor arma un listado "tipo - nombre".
 *   La REGLA de sueldo vive en el visitor, no en la clase -> Visitor agrega
 *   operaciones a una jerarquia estable. Double dispatch sin instanceof.
 *
 * Formulas: Gerente = 2000 + bono(500); Tecnico = 1500 + horas*10;
 *           Vendedor = 1000 + ventas*0.1.
 *
 * SALIDA ESPERADA:
 *   Gerente - Ana
 *   Tecnico - Beto
 *   Vendedor - Cata
 *   Nomina total: $8000.0
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio58_Visitor_Empleados.java && java Ejercicio58_Visitor_Empleados
 */
public class Ejercicio58_Visitor_Empleados {
    public static void main(String[] args) {
        EmpleadoV[] empleados = {
            new Gerente("Ana", 500),
            new Tecnico("Beto", 100),
            new Vendedor("Cata", 20000)
        };

        ReporteVisitor reporte = new ReporteVisitor();
        aplicar(empleados, reporte);

        CalcularSueldoVisitor sueldo = new CalcularSueldoVisitor();
        aplicar(empleados, sueldo);

        System.out.print(reporte.getReporte());
        System.out.println("Nomina total: $" + sueldo.getTotal());
    }

    private static void aplicar(EmpleadoV[] empleados, VisitorEmpleado v) {  // sin loop anidado
        for (EmpleadoV e : empleados) {
            e.aceptar(v);
        }
    }
}

interface VisitorEmpleado {
    void visitar(Gerente g);
    void visitar(Tecnico t);
    void visitar(Vendedor v);
}

abstract class EmpleadoV {
    protected String nombre;
    protected EmpleadoV(String nombre) { this.nombre = nombre; }
    public String getNombre() { return nombre; }
    public abstract void aceptar(VisitorEmpleado v);
}

class Gerente extends EmpleadoV {
    private double bono;
    public Gerente(String nombre, double bono) { super(nombre); this.bono = bono; }
    public double getBono() { return bono; }
    @Override public void aceptar(VisitorEmpleado v) { v.visitar(this); }
}

class Tecnico extends EmpleadoV {
    private int horas;
    public Tecnico(String nombre, int horas) { super(nombre); this.horas = horas; }
    public int getHoras() { return horas; }
    @Override public void aceptar(VisitorEmpleado v) { v.visitar(this); }
}

class Vendedor extends EmpleadoV {
    private double ventas;
    public Vendedor(String nombre, double ventas) { super(nombre); this.ventas = ventas; }
    public double getVentas() { return ventas; }
    @Override public void aceptar(VisitorEmpleado v) { v.visitar(this); }
}

class CalcularSueldoVisitor implements VisitorEmpleado {
    private double total = 0;
    @Override public void visitar(Gerente g)  { total += 2000 + g.getBono(); }
    @Override public void visitar(Tecnico t)  { total += 1500 + t.getHoras() * 10; }
    @Override public void visitar(Vendedor v) { total += 1000 + v.getVentas() * 0.1; }
    public double getTotal() { return total; }
}

class ReporteVisitor implements VisitorEmpleado {
    private String reporte = "";
    @Override public void visitar(Gerente g)  { reporte += "Gerente - " + g.getNombre() + "\n"; }
    @Override public void visitar(Tecnico t)  { reporte += "Tecnico - " + t.getNombre() + "\n"; }
    @Override public void visitar(Vendedor v) { reporte += "Vendedor - " + v.getNombre() + "\n"; }
    public String getReporte() { return reporte; }
}
