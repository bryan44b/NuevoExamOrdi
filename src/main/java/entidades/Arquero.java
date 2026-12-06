package entidades;

public class Arquero extends Personaje {

    private int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        if (punteria < 0) {
            throw new IllegalArgumentException("La puntería no puede ser negativa.");
        }
        if (flechas < 0) {
            throw new IllegalArgumentException("La cantidad de flechas no puede ser negativa.");
        }
        this.punteria = punteria;
        this.flechas = flechas;
    }

    @Override
    public int calcularAtaque() {
        if (flechas <= 0) {
            return 0;
        }
        flechas--;
        return punteria + nivel;
    }

    public void recargarFlechas(int cantidad) {
        if (cantidad > 0) {
            flechas += cantidad;
        }
    }

    public int getPunteria() {
        return punteria;
    }

    public int getFlechas() {
        return flechas;
    }
}
