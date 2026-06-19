/*
 * Nivel 8 — Ejercicio 52: Strategy (descuentos intercambiables)
 *
 * ENUNCIADO:
 *   Interfaz EstrategiaDescuento con un metodo aplicar(monto). Tres concretas
 *   (VIP, Temporada, Sin descuento). Un SelectorDescuento.seleccionar(tipo)
 *   devuelve la estrategia adecuada (Strategy + selector, idioma del curso).
 *   El cliente no conoce la concreta: usa la interfaz.
 *
 * SALIDA ESPERADA:
 *   VIP:       $8000.0
 *   Temporada: $9000.0
 *   Ninguno:   $10000.0
 *
 * CLAVE: algoritmo intercambiable en runtime sin if-gigante en el cliente.
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio52_Strategy_Despacho.java && java Ejercicio52_Strategy_Despacho
 */
public class Ejercicio52_Strategy_Despacho {
    public static void main(String[] args) {
        double monto = 10000;
        EstrategiaDescuento vip       = SelectorDescuento.seleccionar("vip");
        EstrategiaDescuento temporada = SelectorDescuento.seleccionar("temporada");
        EstrategiaDescuento ninguno   = SelectorDescuento.seleccionar("otro");

        System.out.println("VIP:       $" + vip.aplicar(monto));
        System.out.println("Temporada: $" + temporada.aplicar(monto));
        System.out.println("Ninguno:   $" + ninguno.aplicar(monto));
    }
}

interface EstrategiaDescuento {
    double aplicar(double monto);
}

class DescuentoVip implements EstrategiaDescuento {
    @Override public double aplicar(double monto) { return monto * 0.80; }   // 20% off
}

class DescuentoTemporada implements EstrategiaDescuento {
    @Override public double aplicar(double monto) { return monto * 0.90; }   // 10% off
}

class SinDescuento implements EstrategiaDescuento {
    @Override public double aplicar(double monto) { return monto; }
}

class SelectorDescuento {
    public static EstrategiaDescuento seleccionar(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "vip"       -> new DescuentoVip();
            case "temporada" -> new DescuentoTemporada();
            default          -> new SinDescuento();
        };
    }
}
