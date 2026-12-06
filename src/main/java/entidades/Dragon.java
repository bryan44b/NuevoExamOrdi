package entidades;

public class Dragon extends Enemigo {

    private int poderFuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int danoBase, int poderFuego) {
        super(nombre, vidaMaxima, nivel, danoBase);
        // TODO: Inicializar poderFuego
    }

    @Override
    public int calcularAtaque() {
        // TODO: Calcular ataque propio del Dragón (debe causar más daño que el Orco)
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public int getPoderFuego() {
        return poderFuego;
    }
}
