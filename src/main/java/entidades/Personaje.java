package entidades;

import combate.Equipo;
import inventario.Arma;
import inventario.Inventario;
import inventario.Objeto;
import java.util.Collections;
import java.util.List;

public abstract class Personaje extends Combatiente {

    private Inventario inventario;
    private Equipo equipo;
    private Arma armaEquipada;

    public Personaje(String nombre, int vidaMaxima, int nivel, double capacidadInventario) {
        super(nombre, vidaMaxima, nivel);
        // Composición: el personaje crea y controla el ciclo de vida de su propio inventario
        this.inventario = new Inventario(capacidadInventario);
    }

    public void usarObjeto(Objeto obj) {
        if (!estaVivo()) {
            throw new IllegalStateException("Un personaje eliminado no puede usar objetos.");
        }
        if (obj == null) {
            throw new IllegalArgumentException("El objeto a usar no puede ser nulo.");
        }
        obj.usar(this);
    }

    public void equiparArma(Arma arma) {
        this.armaEquipada = arma;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public int getBonusArma() {
        return armaEquipada != null ? armaEquipada.getDanoBase() : 0;
    }

    public void curar(int cantidad) {
        if (!estaVivo() || cantidad <= 0) {
            return;
        }
        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
    }

    /**
     * Al morir definitivamente un personaje, su inventario deja de existir (composición)
     * y los objetos que contenía se devuelven para caer al suelo del mapa (agregación).
     */
    public List<Objeto> soltarObjetos() {
        if (inventario == null) {
            return Collections.emptyList();
        }
        List<Objeto> objetosCaidos = inventario.vaciarYExtraer();
        inventario = null;
        armaEquipada = null;
        return objetosCaidos;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }
}
