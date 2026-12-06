package combate;

import entidades.Guerrero;
import entidades.Orco;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MazmorraTest {

    @Test
    void testHistorialRegistraAtaquesCorrectamente() {
        Guerrero thorin = new Guerrero("Thorin", 100, 3, 15.0, 14); // ataque = 20
        Equipo equipo = new Equipo("Vanguardia");
        equipo.agregarMiembro(thorin);

        Orco orco = new Orco("Grom", 35, 2, 10, 5); // ataque = 17
        Mazmorra mazmorra = new Mazmorra("Cueva Oscura", equipo, List.of(orco));

        mazmorra.iniciarCombate();

        List<RegistroCombate> historial = mazmorra.getHistorial();
        assertFalse(historial.isEmpty());

        // Primer ataque: Thorin -> Grom con 20 de daño
        RegistroCombate primero = historial.get(0);
        assertEquals("Thorin", primero.getAtacante());
        assertEquals("Grom", primero.getObjetivo());
        assertEquals(20, primero.getDanoCausado());

        // El historial debe ser de solo lectura
        assertThrows(UnsupportedOperationException.class, () -> historial.add(primero));

        // Al terminar, el equipo se disuelve sin eliminar al personaje sobreviviente
        assertTrue(equipo.getMiembros().isEmpty());
        assertNull(thorin.getEquipo());
        assertTrue(thorin.estaVivo());
    }
}
