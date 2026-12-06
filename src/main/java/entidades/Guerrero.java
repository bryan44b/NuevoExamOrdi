package entidades;

public class Guerrero extends Personaje {

    private int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int fuerza) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        // TODO: Inicializar fuerza
    }

    @Override
    public int calcularAtaque() {
        // TODO: fuerza + 2 * nivel
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public int getFuerza() {
        return fuerza;
    }
}
