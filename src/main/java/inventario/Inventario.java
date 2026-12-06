package inventario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {

    private double capacidadMaxima;
    private List<Objeto> objetos;

    public Inventario(double capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad máxima del inventario debe ser mayor que 0.");
        }
        this.capacidadMaxima = capacidadMaxima;
        this.objetos = new ArrayList<>();
    }

    /**
     * Método sobrecargado (R6): agrega un solo objeto al inventario validando
     * que no se exceda la capacidad máxima de peso.
     *
     * @param obj objeto a agregar
     * @throws IllegalStateException si agregar el objeto excede la capacidad máxima
     */
    public void agregar(Objeto obj) {
        if (obj == null) {
            throw new IllegalArgumentException("No se puede agregar un objeto nulo al inventario.");
        }
        double pesoResultante = getPesoActual() + obj.getPeso();
        if (pesoResultante > capacidadMaxima) {
            throw new IllegalStateException(
                    "Capacidad excedida al agregar '" + obj.getNombre() + "': peso resultante "
                            + pesoResultante + " kg supera el máximo de " + capacidadMaxima + " kg."
            );
        }
        objetos.add(obj);
    }

    /**
     * Método sobrecargado (R6): agrega una lista de objetos validando previamente
     * que el peso combinado no exceda la capacidad máxima.
     *
     * @param objs lista de objetos a agregar
     * @throws IllegalStateException si el peso total excede la capacidad máxima
     */
    public void agregar(List<Objeto> objs) {
        if (objs == null) {
            throw new IllegalArgumentException("La lista de objetos no puede ser nula.");
        }
        double pesoAdicional = 0.0;
        for (Objeto obj : objs) {
            if (obj == null) {
                throw new IllegalArgumentException("La lista contiene un objeto nulo.");
            }
            pesoAdicional += obj.getPeso();
        }
        double pesoResultante = getPesoActual() + pesoAdicional;
        if (pesoResultante > capacidadMaxima) {
            throw new IllegalStateException(
                    "Capacidad excedida al agregar lista de objetos: peso resultante "
                            + pesoResultante + " kg supera el máximo de " + capacidadMaxima + " kg."
            );
        }
        objetos.addAll(objs);
    }

    public boolean quitar(Objeto obj) {
        return objetos.remove(obj);
    }

    public double getPesoActual() {
        double total = 0.0;
        for (Objeto obj : objetos) {
            total += obj.getPeso();
        }
        return total;
    }

    public List<Objeto> listarContenido() {
        return Collections.unmodifiableList(new ArrayList<>(objetos));
    }

    public List<Objeto> vaciarYExtraer() {
        List<Objeto> extraidos = new ArrayList<>(objetos);
        objetos.clear();
        return extraidos;
    }

    public double getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
