package entidades;

public abstract class Enemigo extends Combatiente {

    protected int danoBase;

    public Enemigo(String nombre, int vidaMaxima, int nivel, int danoBase) {
        super(nombre, vidaMaxima, nivel);
        if (danoBase < 0) {
            throw new IllegalArgumentException("El daño base del enemigo no puede ser negativo.");
        }
        this.danoBase = danoBase;
    }

    @Override
    public abstract int calcularAtaque();

    public int getDanoBase() {
        return danoBase;
    }
}
