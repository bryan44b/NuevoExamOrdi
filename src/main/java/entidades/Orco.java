package entidades;

public class Orco extends Enemigo {

    private int furia;

    public Orco(String nombre, int vidaMaxima, int nivel, int danoBase, int furia) {
        super(nombre, vidaMaxima, nivel, danoBase);
        if (furia < 0) {
            throw new IllegalArgumentException("La furia no puede ser negativa.");
        }
        this.furia = furia;
    }

    @Override
    public int calcularAtaque() {
        return danoBase + furia + nivel;
    }

    public int getFuria() {
        return furia;
    }
}
