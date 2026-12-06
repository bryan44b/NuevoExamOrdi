package entidades;

public class Dragon extends Enemigo {

    private int poderFuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int danoBase, int poderFuego) {
        super(nombre, vidaMaxima, nivel, danoBase);
        if (poderFuego < 0) {
            throw new IllegalArgumentException("El poder de fuego no puede ser negativo.");
        }
        this.poderFuego = poderFuego;
    }

    @Override
    public int calcularAtaque() {
        return danoBase + 2 * poderFuego + 2 * nivel;
    }

    public int getPoderFuego() {
        return poderFuego;
    }
}
