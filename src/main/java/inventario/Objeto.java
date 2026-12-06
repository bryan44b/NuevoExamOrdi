package inventario;

import entidades.Personaje;

public abstract class Objeto {

    protected String nombre;
    protected double peso;

    public Objeto(String nombre, double peso) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del objeto no puede estar vacío.");
        }
        if (peso < 0) {
            throw new IllegalArgumentException("El peso del objeto no puede ser negativo.");
        }
        this.nombre = nombre;
        this.peso = peso;
    }

    public abstract void usar(Personaje p);

    public String getNombre() {
        return nombre;
    }

    public double getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return nombre + " (" + peso + " kg)";
    }
}
