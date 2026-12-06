package inventario;

import entidades.Guerrero;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventarioTest {

    @Test
    void testRechazaObjetoQueExcedeCapacidad() {
        Inventario inventario = new Inventario(10.0);
        Arma espada = new Arma("Espada", 6.0, 8);
        Pocion pocion = new Pocion("Poción", 2.0, 20);
        Arma martilloPesado = new Arma("Martillo Pesado", 5.0, 12);

        // Prueba sobrecarga agregar(List<Objeto>)
        inventario.agregar(List.of(espada, pocion));
        assertEquals(8.0, inventario.getPesoActual(), 0.001);

        // Exceder la capacidad lanza excepción con mensaje claro
        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> inventario.agregar(martilloPesado)
        );
        assertTrue(ex.getMessage().contains("Capacidad excedida"));
        assertEquals(2, inventario.listarContenido().size());
    }

    @Test
    void testEliminarPersonajeSueltaObjetosAlSuelo() {
        Guerrero guerrero = new Guerrero("Thorin", 50, 2, 20.0, 10);
        Arma espada = new Arma("Espada", 5.0, 7);
        Pocion pocion = new Pocion("Poción", 1.5, 25);
        guerrero.getInventario().agregar(List.of(espada, pocion));

        guerrero.recibirDano(50);
        assertFalse(guerrero.estaVivo());

        List<Objeto> enSuelo = guerrero.soltarObjetos();

        // Composición: el inventario deja de existir
        assertNull(guerrero.getInventario());
        // Agregación: los objetos siguen existiendo en el suelo
        assertEquals(2, enSuelo.size());
        assertTrue(enSuelo.contains(espada));
        assertTrue(enSuelo.contains(pocion));
    }
}
