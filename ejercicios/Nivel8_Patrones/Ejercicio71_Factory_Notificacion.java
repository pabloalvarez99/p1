/*
 * Nivel 8 — Ejercicio 71: Factory (notificaciones por canal)
 *
 * ENUNCIADO:
 *   NotificacionFactory.crear(tipo, destino) -> Email/SMS/Push. Leer specs
 *   "tipo;destino", crear vía factory y enviar cada una (mensaje polimórfico).
 *
 * SALIDA ESPERADA:
 *   Email -> ana@mail.com
 *   SMS -> +56912345678
 *   Push -> device-7
 *
 * COMPILAR/CORRER:
 *   javac Ejercicio71_Factory_Notificacion.java && java Ejercicio71_Factory_Notificacion
 */
public class Ejercicio71_Factory_Notificacion {
    public static void main(String[] args) {
        String[] specs = { "email;ana@mail.com", "sms;+56912345678", "push;device-7" };
        Notificacion[] notis = new Notificacion[specs.length];
        int n = 0;
        for (String spec : specs) {
            notis[n] = crearDesdeSpec(spec);
            n++;
        }
        for (Notificacion noti : notis) {
            System.out.println(noti.enviar());
        }
    }

    private static Notificacion crearDesdeSpec(String spec) {
        String[] p = spec.split(";");
        return NotificacionFactory.crear(p[0], p[1]);
    }
}

class NotificacionFactory {
    public static Notificacion crear(String tipo, String destino) {
        return switch (tipo.toLowerCase()) {
            case "email" -> new Email(destino);
            case "sms"   -> new SMS(destino);
            case "push"  -> new Push(destino);
            default -> throw new IllegalArgumentException("Canal no valido: " + tipo);
        };
    }
}

abstract class Notificacion {
    protected String destino;
    protected Notificacion(String destino) { this.destino = destino; }
    public abstract String enviar();
}

class Email extends Notificacion {
    public Email(String destino) { super(destino); }
    @Override public String enviar() { return "Email -> " + destino; }
}

class SMS extends Notificacion {
    public SMS(String destino) { super(destino); }
    @Override public String enviar() { return "SMS -> " + destino; }
}

class Push extends Notificacion {
    public Push(String destino) { super(destino); }
    @Override public String enviar() { return "Push -> " + destino; }
}
