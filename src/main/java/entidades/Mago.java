package entidades;

public class Mago extends Personaje {

    private int mana;
    private int poderMagico;

    public Mago(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int mana, int poderMagico) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        // TODO: Inicializar mana y poderMagico
    }

    @Override
    public int calcularAtaque() {
        // TODO: 2 * poderMagico + nivel (gasta 10 de maná; si no alcanza, retorna 0)
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public void recargarMana(int cantidad) {
        // TODO: Incrementar mana
    }

    public int getMana() {
        return mana;
    }

    public int getPoderMagico() {
        return poderMagico;
    }
}
