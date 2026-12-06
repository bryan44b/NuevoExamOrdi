package combate;

import entidades.Personaje;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {

    public static final int MAX_MIEMBROS = 3;

    private String nombre;
    private int capacidadMaxima;
    private List<Personaje> miembros;

    public Equipo(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacío.");
        }
        this.nombre = nombre;
        this.capacidadMaxima = MAX_MIEMBROS;
        this.miembros = new ArrayList<>();
    }

    public void agregarMiembro(Personaje p) {
        if (p == null) {
            throw new IllegalArgumentException("No se puede agregar un personaje nulo al equipo.");
        }
        if (miembros.contains(p)) {
            return;
        }
        if (miembros.size() >= capacidadMaxima) {
            throw new IllegalStateException(
                    "El equipo '" + nombre + "' ya alcanzó su capacidad máxima de " + capacidadMaxima + " personajes."
            );
        }
        if (p.getEquipo() != null && p.getEquipo() != this) {
            p.getEquipo().removerMiembro(p);
        }
        miembros.add(p);
        p.setEquipo(this);
    }

    public void removerMiembro(Personaje p) {
        if (miembros.remove(p)) {
            if (p.getEquipo() == this) {
                p.setEquipo(null);
            }
        }
    }

    public void disolver() {
        for (Personaje p : miembros) {
            if (p.getEquipo() == this) {
                p.setEquipo(null);
            }
        }
        miembros.clear();
    }

    public boolean tieneVivos() {
        for (Personaje p : miembros) {
            if (p.estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public List<Personaje> getMiembros() {
        return Collections.unmodifiableList(new ArrayList<>(miembros));
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
