package entidades;

public abstract class Combatiente {

    protected String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected int nivel;

    public Combatiente(String nombre, int vidaMaxima, int nivel) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del combatiente no puede estar vacío.");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida máxima debe ser mayor que 0.");
        }
        if (nivel < 1) {
            throw new IllegalArgumentException("El nivel debe ser al menos 1.");
        }
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public void recibirDano(int dano) {
        if (dano <= 0 || !estaVivo()) {
            return;
        }
        vidaActual = Math.max(0, vidaActual - dano);
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    /**
     * Método sobrecargado (R6): ataca a un objetivo usando el daño calculado
     * polimórficamente por el combatiente.
     *
     * @param objetivo combatiente que recibe el ataque
     * @return daño efectivamente infligido
     */
    public int atacar(Combatiente objetivo) {
        if (!estaVivo() || objetivo == null || !objetivo.estaVivo()) {
            return 0;
        }
        int dano = Math.max(0, calcularAtaque());
        objetivo.recibirDano(dano);
        return dano;
    }

    /**
     * Método sobrecargado (R6): ataca a un objetivo aplicando una bonificación
     * adicional de daño (por ejemplo, de un arma equipada o golpe crítico).
     *
     * @param objetivo combatiente que recibe el ataque
     * @param bonus    daño adicional a sumar si el ataque base es efectivo
     * @return daño efectivamente infligido
     */
    public int atacar(Combatiente objetivo, int bonus) {
        if (!estaVivo() || objetivo == null || !objetivo.estaVivo()) {
            return 0;
        }
        int ataqueBase = Math.max(0, calcularAtaque());
        if (ataqueBase == 0) {
            return 0;
        }
        int dano = ataqueBase + Math.max(0, bonus);
        objetivo.recibirDano(dano);
        return dano;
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
