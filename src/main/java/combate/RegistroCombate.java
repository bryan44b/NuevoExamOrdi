package combate;

public final class RegistroCombate {

    private final String atacante;
    private final String objetivo;
    private final int danoCausado;

    public RegistroCombate(String atacante, String objetivo, int danoCausado) {
        this.atacante = atacante;
        this.objetivo = objetivo;
        this.danoCausado = danoCausado;
    }

    public String getAtacante() {
        return atacante;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public int getDanoCausado() {
        return danoCausado;
    }

    @Override
    public String toString() {
        return atacante + " atacó a " + objetivo + " causando " + danoCausado + " de daño";
    }
}
