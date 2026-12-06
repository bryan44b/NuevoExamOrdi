package entidades;

public abstract class Combatiente {

    protected String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected int nivel;

    public Combatiente(String nombre, int vidaMaxima, int nivel) {
        // TODO: Inicializar atributos validando vidaActual <= vidaMaxima y >= 0
    }

    public void recibirDano(int dano) {
        // TODO: Restar daño asegurando que vidaActual nunca baje de 0
    }

    public boolean estaVivo() {
        // TODO: Retornar true si vidaActual > 0
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /**
     * Método sobrecargado: ataca a un objetivo usando el daño calculado del combatiente.
     */
    public int atacar(Combatiente objetivo) {
        // TODO: Calcular ataque, aplicar daño al objetivo y retornar el daño causado
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /**
     * Método sobrecargado: ataca a un objetivo aplicando una bonificación adicional de daño.
     */
    public int atacar(Combatiente objetivo, int bonus) {
        // TODO: Calcular ataque + bonus, aplicar daño al objetivo y retornar el daño causado
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public abstract int calcularAtaque();

    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getNivel() {
        return nivel;
    }
}
