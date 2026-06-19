/*
 * Nivel 8 — Ejercicio 66: Strategy (costo de envio intercambiable)
 *
 * ENUNCIADO:
 *   EstrategiaEnvio.costo(pesoKg) con 3 variantes (normal/express/retiro).
 *   SelectorEnvio.seleccionar(tipo) devuelve la estrategia. El cliente solo usa
 *   la interfaz. Formulas: normal=1000+peso*200, express=3000+peso*500, retiro=0.
 *
 * SALIDA ESPERADA (peso=5):
 *   Normal:  $2000.0
 *   Express: $5500.0
 *   Retiro:  $0.0
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio66_Strategy_Envio.java && java Ejercicio66_Strategy_Envio
 */
public class Ejercicio66_Strategy_Envio {
    public static void main(String[] args) {
        double peso = 5;
        EstrategiaEnvio normal  = SelectorEnvio.seleccionar("normal");
        EstrategiaEnvio express = SelectorEnvio.seleccionar("express");
        EstrategiaEnvio retiro  = SelectorEnvio.seleccionar("retiro");
        System.out.println("Normal:  $" + normal.costo(peso));
        System.out.println("Express: $" + express.costo(peso));
        System.out.println("Retiro:  $" + retiro.costo(peso));
    }
}

interface EstrategiaEnvio {
    double costo(double pesoKg);
}

class EnvioNormal implements EstrategiaEnvio {
    @Override public double costo(double pesoKg) { return 1000 + pesoKg * 200; }
}

class EnvioExpress implements EstrategiaEnvio {
    @Override public double costo(double pesoKg) { return 3000 + pesoKg * 500; }
}

class EnvioRetiro implements EstrategiaEnvio {
    @Override public double costo(double pesoKg) { return 0; }
}

class SelectorEnvio {
    public static EstrategiaEnvio seleccionar(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "express" -> new EnvioExpress();
            case "retiro"  -> new EnvioRetiro();
            default        -> new EnvioNormal();
        };
    }
}
