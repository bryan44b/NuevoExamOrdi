package entidades;

public class Guerrero extends Personaje {

    private int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int fuerza) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        if (fuerza < 0) {
            throw new IllegalArgumentException("La fuerza no puede ser negativa.");
        }
        this.fuerza = fuerza;
    }

    @Override
    public int calcularAtaque() {
        return fuerza + 2 * nivel;
    }

    public int getFuerza() {
        return fuerza;
    }
}
