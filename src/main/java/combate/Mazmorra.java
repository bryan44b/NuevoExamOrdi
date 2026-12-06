package combate;

import entidades.Combatiente;
import entidades.Enemigo;
import entidades.Personaje;
import inventario.Objeto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazmorra {

    private String nombre;
    private Equipo equipo;
    private List<Enemigo> enemigos;
    private List<RegistroCombate> historial;
    private List<Objeto> objetosEnSuelo;

    public Mazmorra(String nombre, Equipo equipo, List<Enemigo> enemigos) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la mazmorra no puede estar vacío.");
        }
        if (equipo == null || equipo.getMiembros().isEmpty()) {
            throw new IllegalArgumentException("La mazmorra requiere un equipo con al menos un personaje.");
        }
        if (enemigos == null || enemigos.isEmpty()) {
            throw new IllegalArgumentException("La mazmorra requiere al menos un enemigo.");
        }
        this.nombre = nombre;
        this.equipo = equipo;
        this.enemigos = new ArrayList<>(enemigos);
        this.historial = new ArrayList<>();
        this.objetosEnSuelo = new ArrayList<>();
    }

    public void iniciarCombate() {
        int ronda = 1;
        while (!estaTerminada()) {
            System.out.println("--- Ronda " + ronda + " en " + nombre + " ---");
            ejecutarRonda();
            ronda++;
        }
        equipo.disolver();
    }

    public void ejecutarRonda() {
        // Turno de los personajes vivos
        for (Personaje personaje : equipo.getMiembros()) {
            if (!personaje.estaVivo()) {
                continue;
            }
            Enemigo objetivo = primerEnemigoVivo();
            if (objetivo == null) {
                break;
            }
            int bonus = personaje.getBonusArma();
            int dano = (bonus > 0)
                    ? personaje.atacar(objetivo, bonus)
                    : personaje.atacar(objetivo);
            registrarAtaque(personaje, objetivo, dano);
        }

        // Turno de los enemigos vivos
        for (Enemigo enemigo : enemigos) {
            if (!enemigo.estaVivo()) {
                continue;
            }
            Personaje objetivo = primerPersonajeVivo();
            if (objetivo == null) {
                break;
            }
            int dano = enemigo.atacar(objetivo);
            registrarAtaque(enemigo, objetivo, dano);

            if (!objetivo.estaVivo() && objetivo.getInventario() != null) {
                List<Objeto> caidos = objetivo.soltarObjetos();
                objetosEnSuelo.addAll(caidos);
                System.out.println("  [!] " + objetivo.getNombre()
                        + " ha sido eliminado. Su inventario desapareció y cayeron al suelo "
                        + caidos.size() + " objeto(s): " + caidos);
            }
        }
        if (estaTerminada()) {
            equipo.disolver();
        }
    }

    private void registrarAtaque(Combatiente atacante, Combatiente objetivo, int dano) {
        RegistroCombate registro = new RegistroCombate(atacante.getNombre(), objetivo.getNombre(), dano);
        historial.add(registro);
        System.out.println("  " + registro + " (vida restante de " + objetivo.getNombre() + ": " + objetivo.getVidaActual() + ")");
    }

    public boolean estaTerminada() {
        return !equipo.tieneVivos() || primerEnemigoVivo() == null;
    }

    private Enemigo primerEnemigoVivo() {
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) {
                return e;
            }
        }
        return null;
    }

    private Personaje primerPersonajeVivo() {
        for (Personaje p : equipo.getMiembros()) {
            if (p.estaVivo()) {
                return p;
            }
        }
        return null;
    }

    public List<RegistroCombate> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public List<Objeto> getObjetosEnSuelo() {
        return Collections.unmodifiableList(objetosEnSuelo);
    }

    public String getNombre() {
        return nombre;
    }
}
