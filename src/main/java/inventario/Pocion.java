package inventario;

import entidades.Personaje;

public class Pocion extends Objeto {

    private int vidaRestaurada;

    public Pocion(String nombre, double peso, int vidaRestaurada) {
        super(nombre, peso);
        if (vidaRestaurada <= 0) {
            throw new IllegalArgumentException("La vida restaurada debe ser mayor que 0.");
        }
        this.vidaRestaurada = vidaRestaurada;
    }

    @Override
    public void usar(Personaje p) {
        if (p == null || !p.estaVivo()) {
            throw new IllegalStateException("No se puede usar una poción en un personaje inválido o eliminado.");
        }
        p.curar(vidaRestaurada);
        if (p.getInventario() != null) {
            p.getInventario().quitar(this);
        }
    }

    public int getVidaRestaurada() {
        return vidaRestaurada;
    }

    @Override
    public String toString() {
        return nombre + " [Poción, +" + vidaRestaurada + " HP, peso=" + peso + " kg]";
    }
}
