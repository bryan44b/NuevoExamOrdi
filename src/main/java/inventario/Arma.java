package inventario;

import entidades.Personaje;

public class Arma extends Objeto {

    private int danoBase;

    public Arma(String nombre, double peso, int danoBase) {
        super(nombre, peso);
        if (danoBase < 0) {
            throw new IllegalArgumentException("El daño base del arma no puede ser negativo.");
        }
        this.danoBase = danoBase;
    }

    @Override
    public void usar(Personaje p) {
        if (p == null || !p.estaVivo()) {
            throw new IllegalStateException("No se puede usar el arma sobre un personaje inválido o eliminado.");
        }
        p.equiparArma(this);
    }

    public int getDanoBase() {
        return danoBase;
    }

    @Override
    public String toString() {
        return nombre + " [Arma, daño=" + danoBase + ", peso=" + peso + " kg]";
    }
}
