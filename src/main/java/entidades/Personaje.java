package entidades;

import combate.Equipo;
import inventario.Inventario;
import inventario.Objeto;
import java.util.List;

public abstract class Personaje extends Combatiente {

    private Inventario inventario;
    private Equipo equipo;

    public Personaje(String nombre, int vidaMaxima, int nivel, double capacidadInventario) {
        super(nombre, vidaMaxima, nivel);
        // TODO: Composición — crear el Inventario dentro de Personaje
    }

    public void usarObjeto(Objeto obj) {
        // TODO: Usar el objeto sobre este personaje
    }

    public void curar(int cantidad) {
        // TODO: Restaurar vida sin superar vidaMaxima
    }

    public List<Objeto> soltarObjetos() {
        // TODO: Extraer los objetos del inventario, eliminar referencia al inventario (null) y devolverlos para que caigan al suelo
        throw new UnsupportedOperationException("Pendiente de implementar");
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
