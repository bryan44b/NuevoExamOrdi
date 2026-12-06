package entidades;

public abstract class Enemigo extends Combatiente {

    protected int danoBase;

    public Enemigo(String nombre, int vidaMaxima, int nivel, int danoBase) {
        super(nombre, vidaMaxima, nivel);
        // TODO: Inicializar danoBase
    }

    @Override
    public abstract int calcularAtaque();

    public int getDanoBase() {
        return danoBase;
    }
}
