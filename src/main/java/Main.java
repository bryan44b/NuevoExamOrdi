import combate.Equipo;
import combate.Mazmorra;
import combate.RegistroCombate;
import entidades.Arquero;
import entidades.Dragon;
import entidades.Enemigo;
import entidades.Guerrero;
import entidades.Jugador;
import entidades.Mago;
import entidades.Orco;
import entidades.Personaje;
import inventario.Arma;
import inventario.Objeto;
import inventario.Pocion;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("          CRÓNICAS DE ÉBANO — SIMULACIÓN            ");
        System.out.println("====================================================\n");

        // 1. Crear Guerrero, Mago y Arquero con inventario, al menos 1 Arma y 2 Pocion
        System.out.println(">>> 1. Creación de personajes, inventarios y prueba de capacidad");
        Guerrero thorin = new Guerrero("Thorin", 70, 3, 15.0, 14);
        Mago lyra = new Mago("Lyra", 85, 4, 10.0, 60, 16);
        Arquero kael = new Arquero("Kael", 80, 3, 12.0, 18, 10);

        Jugador jugador1 = new Jugador("Jugador1");
        jugador1.controlar(thorin);

        Arma espadaLarga = new Arma("Espada Larga", 5.0, 6);
        Arma baculoArcano = new Arma("Báculo Arcano", 3.0, 5);
        Arma arcoElfico = new Arma("Arco Élfico", 2.5, 5);

        Pocion pocionMenor = new Pocion("Poción Menor", 1.5, 20);
        Pocion pocionGrande = new Pocion("Poción Grande", 2.0, 35);
        Pocion pocionMedia = new Pocion("Poción de Vida", 1.5, 25);

        // Uso de método sobrecargado agregar(List<Objeto>) y agregar(Objeto)
        thorin.getInventario().agregar(List.of(espadaLarga, pocionMenor, pocionGrande));
        lyra.getInventario().agregar(List.of(baculoArcano, pocionMedia));
        kael.getInventario().agregar(arcoElfico);

        thorin.usarObjeto(espadaLarga);
        lyra.usarObjeto(baculoArcano);
        kael.usarObjeto(arcoElfico);

        System.out.println("  Inventario de " + thorin.getNombre() + " (" + thorin.getInventario().getPesoActual()
                + "/" + thorin.getInventario().getCapacidadMaxima() + " kg): " + thorin.getInventario().listarContenido());
        System.out.println("  Inventario de " + lyra.getNombre() + " (" + lyra.getInventario().getPesoActual()
                + "/" + lyra.getInventario().getCapacidadMaxima() + " kg): " + lyra.getInventario().listarContenido());
        System.out.println("  Inventario de " + kael.getNombre() + " (" + kael.getInventario().getPesoActual()
                + "/" + kael.getInventario().getCapacidadMaxima() + " kg): " + kael.getInventario().listarContenido());

        // Intentar exceder la capacidad de un inventario
        try {
            Arma yunqueGigante = new Arma("Yunque de Hierro", 20.0, 15);
            thorin.getInventario().agregar(yunqueGigante);
        } catch (IllegalStateException ex) {
            System.out.println("  [Excepción capturada - Inventario] " + ex.getMessage());
        }

        // 2. Formar equipo con los tres, intentar agregar un cuarto (excepción) y crear mazmorra
        System.out.println("\n>>> 2. Formación de equipo y creación de mazmorra");
        Equipo vanguardia = new Equipo("Vanguardia de Ébano");
        vanguardia.agregarMiembro(thorin);
        vanguardia.agregarMiembro(lyra);
        vanguardia.agregarMiembro(kael);
        System.out.println("  Equipo '" + vanguardia.getNombre() + "' formado con " + vanguardia.getMiembros().size() + " miembros.");

        try {
            Guerrero cuartoHeroe = new Guerrero("Bram", 90, 2, 10.0, 10);
            vanguardia.agregarMiembro(cuartoHeroe);
        } catch (IllegalStateException ex) {
            System.out.println("  [Excepción capturada - Equipo] " + ex.getMessage());
        }

        Orco orco = new Orco("Grom el Orco", 75, 2, 10, 6);
        Dragon dragon = new Dragon("Ignis el Dragón", 180, 4, 16, 12);
        Mazmorra mazmorra = new Mazmorra("Caverna de Ceniza", vanguardia, List.of(orco, dragon));
        System.out.println("  Mazmorra '" + mazmorra.getNombre() + "' creada con enemigos: "
                + orco.getNombre() + " y " + dragon.getNombre() + ".");

        // 3. Simular mazmorra por rondas usando una poción durante el combate
        System.out.println("\n>>> 3. Simulación de combate por rondas");
        int ronda = 1;
        boolean pocionUsada = false;
        while (!mazmorra.estaTerminada()) {
            System.out.println("--- Ronda " + ronda + " ---");
            mazmorra.ejecutarRonda();

            if (!pocionUsada && thorin.estaVivo() && thorin.getVidaActual() < thorin.getVidaMaxima()) {
                int vidaAntes = thorin.getVidaActual();
                thorin.usarObjeto(pocionMenor);
                pocionUsada = true;
                System.out.println("  [+] " + thorin.getNombre() + " usó " + pocionMenor.getNombre()
                        + " (vida: " + vidaAntes + " -> " + thorin.getVidaActual()
                        + "). Restante en inventario: " + thorin.getInventario().listarContenido());
            }
            ronda++;
        }

        System.out.println("\n>>> Estado tras el combate:");
        System.out.println("  ¿" + thorin.getNombre() + " está vivo? " + thorin.estaVivo());
        System.out.println("  Inventario de " + thorin.getNombre() + ": "
                + (thorin.getInventario() == null ? "null (ya no existe)" : thorin.getInventario().listarContenido()));
        System.out.println("  Objetos en el suelo del mapa (" + mazmorra.getObjetosEnSuelo().size() + "): "
                + mazmorra.getObjetosEnSuelo());

        // 4. Mostrar disolución del equipo, sobrevivientes pasando a un equipo nuevo e historial
        System.out.println("\n>>> 4. Disolución del equipo, sobrevivientes e historial de combates");
        System.out.println("  Miembros restantes en '" + vanguardia.getNombre() + "' tras disolverse: "
                + vanguardia.getMiembros().size());

        Equipo nuevoEquipo = new Equipo("Renacidos de Ébano");
        for (Personaje p : List.of(thorin, lyra, kael)) {
            if (p.estaVivo()) {
                nuevoEquipo.agregarMiembro(p);
            }
        }
        System.out.println("  Personajes sobrevivientes integrados en '" + nuevoEquipo.getNombre() + "':");
        for (Personaje sobreviviente : nuevoEquipo.getMiembros()) {
            System.out.println("    - " + sobreviviente.getNombre()
                    + " (vida: " + sobreviviente.getVidaActual() + "/" + sobreviviente.getVidaMaxima()
                    + ", equipo actual: " + sobreviviente.getEquipo().getNombre() + ")");
        }

        System.out.println("\n>>> Historial completo de combates (" + mazmorra.getHistorial().size() + " registros):");
        int i = 1;
        for (RegistroCombate reg : mazmorra.getHistorial()) {
            System.out.println("  " + i + ". " + reg);
            i++;
        }
    }
}
