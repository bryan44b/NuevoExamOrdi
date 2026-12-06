package entidades;

public class Orco extends Enemigo {

    private int furia;

    public Orco(String nombre, int vidaMaxima, int nivel, int danoBase, int furia) {
        super(nombre, vidaMaxima, nivel, danoBase);
        // TODO: Inicializar furia
    }

    @Override
    public int calcularAtaque() {
        // TODO: Calcular ataque propio del Orco
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public int getFuria() {
        return furia;
    }
}
