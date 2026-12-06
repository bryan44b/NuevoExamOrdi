package combate;

import entidades.Arquero;
import entidades.Guerrero;
import entidades.Mago;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EquipoTest {

    @Test
    void testRechazaCuartoMiembro() {
        Equipo equipo = new Equipo("Vanguardia");
        Guerrero g1 = new Guerrero("Thorin", 100, 1, 10.0, 10);
        Mago m1 = new Mago("Lyra", 80, 1, 10.0, 30, 10);
        Arquero a1 = new Arquero("Kael", 80, 1, 10.0, 10, 10);
        Guerrero g2 = new Guerrero("Bram", 100, 1, 10.0, 10);

        equipo.agregarMiembro(g1);
        equipo.agregarMiembro(m1);
        equipo.agregarMiembro(a1);

        assertEquals(3, equipo.getMiembros().size());
        assertThrows(IllegalStateException.class, () -> equipo.agregarMiembro(g2));
    }

    @Test
    void testCambioDeEquipoYDisolucionConservaPersonajes() {
        Equipo equipoA = new Equipo("Alfa");
        Equipo equipoB = new Equipo("Beta");
        Guerrero thorin = new Guerrero("Thorin", 100, 1, 10.0, 10);
        Mago lyra = new Mago("Lyra", 80, 1, 10.0, 30, 10);

        equipoA.agregarMiembro(thorin);
        equipoA.agregarMiembro(lyra);

        // Cambio de equipo: al agregar a equipoB, sale de equipoA
        equipoB.agregarMiembro(thorin);
        assertEquals(equipoB, thorin.getEquipo());
        assertFalse(equipoA.getMiembros().contains(thorin));
        assertTrue(equipoB.getMiembros().contains(thorin));

        // Disolución: conserva a los personajes vivos y sin equipo
        equipoB.disolver();
        assertTrue(equipoB.getMiembros().isEmpty());
        assertNull(thorin.getEquipo());
        assertTrue(thorin.estaVivo());
    }
}
