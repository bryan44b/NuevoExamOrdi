package entidades;

public class Mago extends Personaje {

    public static final int COSTO_MANA_HECHIZO = 10;

    private int mana;
    private int poderMagico;

    public Mago(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int mana, int poderMagico) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        if (mana < 0) {
            throw new IllegalArgumentException("El maná no puede ser negativo.");
        }
        if (poderMagico < 0) {
            throw new IllegalArgumentException("El poder mágico no puede ser negativo.");
        }
        this.mana = mana;
        this.poderMagico = poderMagico;
    }

    @Override
    public int calcularAtaque() {
        if (mana < COSTO_MANA_HECHIZO) {
            return 0;
        }
        mana -= COSTO_MANA_HECHIZO;
        return 2 * poderMagico + nivel;
    }

    public void recargarMana(int cantidad) {
        if (cantidad > 0) {
            mana += cantidad;
        }
    }

    public int getMana() {
        return mana;
    }

    public int getPoderMagico() {
        return poderMagico;
    }
}
