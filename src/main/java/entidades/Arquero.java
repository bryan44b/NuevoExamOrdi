package entidades;

public class Arquero extends Personaje {

    private int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        // TODO: Inicializar punteria y flechas
    }

    @Override
    public int calcularAtaque() {
        // TODO: punteria + nivel (gasta 1 flecha; sin flechas retorna 0)
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public void recargarFlechas(int cantidad) {
        // TODO: Incrementar flechas
    }

    public int getPunteria() {
        return punteria;
    }

    public int getFlechas() {
        return flechas;
    }
}
