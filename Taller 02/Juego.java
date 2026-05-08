import java.io.*;
import java.util.*;

public class Juego {

    static ArrayList<Pokemon> pokedex = new ArrayList<>();
    static ArrayList<String> habitats = new ArrayList<>();
    static ArrayList<Lider> lideres = new ArrayList<>();
    static ArrayList<MiembroAltoMando> altoMando = new ArrayList<>();
    static Jugador jugador;
    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();

    public static void main(String[] args) throws IOException {
        cargarPokedex();
        cargarHabitats();
        cargarGimnasios();
        cargarAltoMando();
        menuInicial();
    }

    // -------- archivos --------

    static void cargarPokedex() throws IOException {
        Scanner f = new Scanner(new File("Pokedex.txt"));
        while (f.hasNextLine()) {
            String l = f.nextLine();
            if (l.isEmpty()) continue;
            String[] s = l.split(";");
            pokedex.add(new Pokemon(
                s[0], s[1], Double.parseDouble(s[2]),
                Integer.parseInt(s[3]), Integer.parseInt(s[4]), Integer.parseInt(s[5]),
                Integer.parseInt(s[6]), Integer.parseInt(s[7]), Integer.parseInt(s[8]),
                s[9]
            ));
        }
        f.close();
    }

    static void cargarHabitats() throws IOException {
        Scanner f = new Scanner(new File("Habitats.txt"));
        while (f.hasNextLine()) {
            String l = f.nextLine().trim();
            if (!l.isEmpty()) habitats.add(l);
        }
        f.close();
    }

    static void cargarGimnasios() throws IOException {
        Scanner f = new Scanner(new File("Gimnasios.txt"));
        while (f.hasNextLine()) {
            String l = f.nextLine();
            if (l.isEmpty()) continue;
            String[] s = l.split(";");
            Lider lid = new Lider(Integer.parseInt(s[0]), s[1], s[2], Integer.parseInt(s[3]));
            for (int i = 4; i < s.length; i++) {
                Pokemon mol = Pokemon.buscar(pokedex, s[i]);
                if (mol != null) lid.agregar(mol.copia());
            }
            lideres.add(lid);
        }
        f.close();
    }

    static void cargarAltoMando() throws IOException {
        Scanner f = new Scanner(new File("Alto Mando.txt"));
        while (f.hasNextLine()) {
            String l = f.nextLine();
            if (l.isEmpty()) continue;
            String[] s = l.split(";");
            MiembroAltoMando m = new MiembroAltoMando(Integer.parseInt(s[0]), s[1]);
            for (int i = 2; i < s.length; i++) {
                Pokemon mol = Pokemon.buscar(pokedex, s[i]);
                if (mol != null) m.agregar(mol.copia());
            }
            altoMando.add(m);
        }
        f.close();
    }

    static boolean cargarRegistros() throws IOException {
        File f = new File("Registros.txt");
        if (!f.exists()) return false;
        Scanner s = new Scanner(f);
        if (!s.hasNextLine()) { s.close(); return false; }
        String[] cab = s.nextLine().split(";");
        if (cab.length < 1 || cab[0].trim().isEmpty()) { s.close(); return false; }
        jugador = new Jugador(cab[0]);
        String medalla = cab.length >= 2 ? cab[1] : "none";
        jugador.setUltimaMedalla(medalla);
        marcarMedalla(medalla);
        while (s.hasNextLine()) {
            String[] p = s.nextLine().split(";");
            if (p.length < 2) continue;
            Pokemon mol = Pokemon.buscar(pokedex, p[0]);
            if (mol == null) continue;
            Pokemon c = mol.copia();
            c.setEstado(p[1]);
            jugador.agregar(c);
        }
        s.close();
        return true;
    }

    static void marcarMedalla(String m) {
        if (m == null || m.equals("none")) return;
        for (Lider l : lideres) {
            l.derrotar();
            if (l.getNombre().equals(m)) return;
        }
    }

    static void resetearLideres() {
        for (Lider l : lideres) {
            l.setEstado("Sin derrotar");
            l.curarTodos();
        }
    }

    static void guardar() throws IOException {
        BufferedWriter w = new BufferedWriter(new FileWriter("Registros.txt"));
        w.write(jugador.getApodo() + ";" + jugador.getUltimaMedalla());
        w.newLine();
        for (Pokemon p : jugador.getPokemons()) {
            w.write(p.getNombre() + ";" + p.getEstado());
            w.newLine();
        }
        w.close();
    }

    // -------- input --------

    static int leerInt() {
        while (true) {
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); }
            catch (Exception e) { System.out.print("Numero invalido. Reintenta: "); }
        }
    }

    // -------- menus --------

    static void menuInicial() throws IOException {
        while (true) {
            System.out.println();
            System.out.println("1) Continuar.");
            System.out.println("2) Nueva Partida.");
            System.out.println("3) Salir.");
            System.out.print("Ingrese Opcion: ");
            int op = leerInt();
            if (op == 1) {
                resetearLideres();
                jugador = null;
                if (!cargarRegistros() || jugador == null) {
                    System.out.println("No hay partida guardada.");
                    continue;
                }
                System.out.println("Bienvenido " + jugador.getApodo() + "!!");
                menuPrincipal();
            } else if (op == 2) {
                System.out.print("Ingrese Apodo: ");
                String a = sc.nextLine().trim();
                if (a.isEmpty()) { System.out.println("Apodo vacio."); continue; }
                jugador = new Jugador(a);
                resetearLideres();
                guardar();
                System.out.println("Bienvenido " + a + "!!");
                menuPrincipal();
            } else if (op == 3) {
                System.out.println("Nos vemos entrenador...");
                return;
            }
        }
    }

    static void menuPrincipal() throws IOException {
        while (true) {
            System.out.println();
            System.out.println(jugador.getApodo() + ", que deseas hacer?");
            System.out.println();
            System.out.println("1) Revisar equipo.");
            System.out.println("2) Salir a capturar.");
            System.out.println("3) Acceso al PC (cambiar Pokemon del equipo).");
            System.out.println("4) Retar un gimnasio.");
            System.out.println("5) Desafio al Alto Mando.");
            System.out.println("6) Curar Pokemon.");
            System.out.println("7) Guardar.");
            System.out.println("8) Guardar y Salir.");
            System.out.print("Ingrese Opcion: ");
            int op = leerInt();
            switch (op) {
                case 1: revisarEquipo(); break;
                case 2: capturar(); break;
                case 3: pc(); break;
                case 4: retarGimnasio(); break;
                case 5: retarAltoMando(); break;
                case 6: jugador.curarTodos(); System.out.println("Tu equipo se ha recuperado!"); break;
                case 7: guardar(); System.out.println("Partida guardada."); break;
                case 8: guardar(); System.out.println("Nos vemos entrenador..."); System.exit(0);
                default: System.out.println("Opcion invalida.");
            }
        }
    }

    static void revisarEquipo() {
        System.out.println();
        System.out.println("Equipo Actual:");
        int lim = jugador.cantEquipo();
        if (lim == 0) { System.out.println("(vacio)"); return; }
        ArrayList<Pokemon> ps = jugador.getPokemons();
        for (int i = 0; i < lim; i++) {
            System.out.println((i + 1) + ") " + ps.get(i).linea());
        }
    }

    // -------- capturar --------

    static void capturar() {
        System.out.println();
        System.out.println("Donde deseas ir a explorar?");
        System.out.println();
        System.out.println("Zonas disponibles:");
        System.out.println();
        for (int i = 0; i < habitats.size(); i++) {
            System.out.println((i + 1) + ") " + habitats.get(i));
        }
        System.out.println((habitats.size() + 1) + ") Volver al menu.");
        System.out.print("Ingrese Zona: ");
        int z = leerInt();
        if (z == habitats.size() + 1) return;
        if (z < 1 || z > habitats.size()) { System.out.println("Zona invalida."); return; }
        Pokemon pick = aleatorio(habitats.get(z - 1));
        if (pick == null) { System.out.println("No hay pokemons en esa zona."); return; }
        System.out.println();
        System.out.println("Oh!! Ha aparecido un increible " + pick.getNombre() + "!!");
        System.out.println();
        System.out.println("Que deseas hacer?");
        System.out.println();
        System.out.println("1) Capturar");
        System.out.println("2) Huir");
        System.out.print("Ingrese Opcion: ");
        int op = leerInt();
        if (op != 1) { System.out.println("Has huido."); return; }
        if (jugador.tiene(pick.getNombre())) {
            System.out.println("Ya tienes un " + pick.getNombre() + "! No se puede repetir.");
            return;
        }
        jugador.agregar(pick.copia());
        System.out.println(pick.getNombre() + " capturado con exito!!");
        System.out.println(pick.getNombre() + " ha sido agregado a tu equipo!");
    }

    // pokemon random respetando %
    static Pokemon aleatorio(String zona) {
        ArrayList<Pokemon> pool = new ArrayList<>();
        double total = 0;
        for (Pokemon p : pokedex) {
            if (p.getHabitat().equals(zona)) {
                pool.add(p);
                total += p.getPorc();
            }
        }
        if (pool.isEmpty()) return null;
        double r = rnd.nextDouble() * total;
        double acc = 0;
        for (Pokemon p : pool) {
            acc += p.getPorc();
            if (r <= acc) return p;
        }
        return pool.get(pool.size() - 1);
    }

    // -------- pc --------

    static void pc() {
        while (true) {
            ArrayList<Pokemon> ps = jugador.getPokemons();
            System.out.println();
            if (ps.isEmpty()) { System.out.println("(PC vacio)"); return; }
            System.out.println("PC:");
            for (int i = 0; i < ps.size(); i++) {
                String marca = i < 6 ? " [Equipo]" : "";
                System.out.println((i + 1) + ") " + ps.get(i).linea() + " - " + ps.get(i).getEstado() + marca);
            }
            System.out.println();
            System.out.println("1) Cambiar Pokemon");
            System.out.println("2) Salir");
            System.out.print("Ingrese Opcion: ");
            int op = leerInt();
            if (op == 2) return;
            if (op != 1) continue;
            System.out.print("Posicion 1: ");
            int a = leerInt() - 1;
            System.out.print("Posicion 2: ");
            int b = leerInt() - 1;
            if (jugador.intercambiar(a, b)) System.out.println("Intercambio listo!");
            else System.out.println("Posiciones invalidas.");
        }
    }

    // -------- gimnasio --------

    static void retarGimnasio() {
        System.out.println();
        System.out.println("A cual Lider deseas retar??");
        System.out.println();
        for (int i = 0; i < lideres.size(); i++) {
            Lider l = lideres.get(i);
            System.out.println((i + 1) + ") " + l.getNombre() + " - Estado: " + l.getEstado());
        }
        System.out.println((lideres.size() + 1) + ") Volver al menu.");
        System.out.print("Ingrese Opcion: ");
        int op = leerInt();
        if (op == lideres.size() + 1) return;
        if (op < 1 || op > lideres.size()) { System.out.println("Opcion invalida."); return; }
        Lider l = lideres.get(op - 1);
        if (op > 1 && !lideres.get(op - 2).estaDerrotado()) {
            System.out.println("Calmado Entrenador!!! No puedes retar a " + l.getNombre()
                    + " sin haber derrotado a los lideres anteriores!!");
            return;
        }
        if (l.estaDerrotado()) { System.out.println("Ya derrotaste a " + l.getNombre() + "."); return; }
        if (jugador.cantEquipo() == 0 || jugador.equipoMuerto()) {
            System.out.println("Tu equipo no esta en condiciones de pelear.");
            return;
        }
        System.out.println();
        System.out.println("Desafiando a " + l.getNombre() + "!!");
        l.curarTodos();
        if (batalla(l.getPokemons(), l.getNombre())) {
            l.derrotar();
            jugador.setUltimaMedalla(l.getNombre());
            System.out.println("Has obtenido la medalla de " + l.getNombre() + "!");
        }
    }

    // -------- alto mando --------

    static void retarAltoMando() {
        if (!jugador.tieneTodasLasMedallas(lideres)) {
            System.out.println("Necesitas las 8 medallas para desafiar al Alto Mando.");
            return;
        }
        System.out.println();
        System.out.println("Desafio al Alto Mando inicia!");
        for (MiembroAltoMando m : altoMando) {
            m.curarTodos();
            if (jugador.equipoMuerto()) {
                System.out.println("Te has quedado sin pokemons. Volviendo al menu...");
                return;
            }
            System.out.println();
            System.out.println("Combate contra " + m.getNombre() + "!");
            if (!batalla(m.getPokemons(), m.getNombre())) {
                System.out.println("Volviendo al menu...");
                return;
            }
        }
        System.out.println("Te has coronado campeon!!");
    }

    // -------- combate --------

    static boolean batalla(ArrayList<Pokemon> rivalPokes, String nombreRival) {
        Pokemon jp = jugador.primerVivoEquipo();
        Pokemon rp = primerVivo(rivalPokes);
        if (jp == null) { System.out.println("Sin pokemons vivos."); return false; }
        System.out.println();
        System.out.println(nombreRival + " saca a " + rp.getNombre() + "!");
        System.out.println(jugador.getApodo() + " saca a " + jp.getNombre() + "!");
        while (true) {
            System.out.println();
            System.out.println("Que deseas hacer?");
            System.out.println("1) Atacar");
            System.out.println("2) Cambiar de pokemon");
            System.out.println("3) Rendirse");
            System.out.print("Ingrese Opcion: ");
            int op = leerInt();
            if (op == 3) { System.out.println("Te has rendido."); return false; }
            if (op == 2) {
                Pokemon nuevo = elegirCambio(jp);
                if (nuevo != null) {
                    jp = nuevo;
                    System.out.println(jugador.getApodo() + " saca a " + jp.getNombre() + "!");
                }
                continue;
            }
            if (op != 1) { System.out.println("Opcion invalida."); continue; }

            int sumJ = jp.stats();
            int sumR = rp.stats();
            System.out.println();
            System.out.println(jp.getNombre() + " -> " + sumJ + " puntos");
            System.out.println(rp.getNombre() + " -> " + sumR + " puntos");
            double mult = TablaTipos.efectividad(jp.getTipo(), rp.getTipo());
            int sumJFinal = (int)(sumJ * mult);
            if (mult != 1.0) {
                if (mult > 1)       System.out.println(jp.getNombre() + " es muy efectivo contra " + rp.getNombre() + "!");
                else if (mult == 0) System.out.println(jp.getNombre() + " no afecta a " + rp.getNombre() + "!");
                else                System.out.println(jp.getNombre() + " no es efectivo contra " + rp.getNombre() + "!");
                System.out.println("Nuevo puntaje:");
                System.out.println(jp.getNombre() + " -> " + sumJFinal + " puntos");
                System.out.println(rp.getNombre() + " -> " + sumR + " puntos");
            }
            if (sumJFinal >= sumR) {
                rp.debilitar();
                System.out.println();
                System.out.println("Ha ganado " + jp.getNombre() + "! " + rp.getNombre() + " ha sido derrotado...");
                Pokemon sig = primerVivo(rivalPokes);
                if (sig == null) {
                    System.out.println("Has derrotado a " + nombreRival + "!");
                    return true;
                }
                rp = sig;
                System.out.println(nombreRival + " saca a " + rp.getNombre() + "!");
            } else {
                jp.debilitar();
                System.out.println();
                System.out.println("Ha ganado " + rp.getNombre() + "! " + jp.getNombre() + " ha sido derrotado...");
                if (jugador.equipoMuerto()) {
                    System.out.println("Te has quedado sin pokemons en tu equipo!");
                    System.out.println("Volviendo al menu...");
                    return false;
                }
                jp = jugador.primerVivoEquipo();
                System.out.println(jugador.getApodo() + " saca a " + jp.getNombre() + "!");
            }
        }
    }

    static Pokemon primerVivo(ArrayList<Pokemon> l) {
        for (Pokemon p : l) if (p.vivo()) return p;
        return null;
    }

    static Pokemon elegirCambio(Pokemon actual) {
        int lim = jugador.cantEquipo();
        ArrayList<Pokemon> ps = jugador.getPokemons();
        System.out.println();
        System.out.println("Equipo:");
        for (int i = 0; i < lim; i++) {
            Pokemon p = ps.get(i);
            System.out.println((i + 1) + ") " + p.linea() + " - " + p.getEstado());
        }
        System.out.print("Numero: ");
        int n = leerInt() - 1;
        if (n < 0 || n >= lim) { System.out.println("Invalido."); return null; }
        Pokemon e = ps.get(n);
        if (!e.vivo())     { System.out.println("Esta debilitado."); return null; }
        if (e == actual)   { System.out.println("Ya esta en combate."); return null; }
        return e;
    }
}
