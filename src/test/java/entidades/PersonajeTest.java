package entidades;

import inventario.Pocion;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonajeTest {

    @Test
    void testAtaqueSubtiposPersonaje() {
        // Guerrero: fuerza + 2 * nivel = 10 + 2*3 = 16
        Guerrero guerrero = new Guerrero("Thorin", 100, 3, 20.0, 10);
        assertEquals(16, guerrero.calcularAtaque());

        // Mago: 2 * poderMagico + nivel = 2*12 + 2 = 26 (gasta 10 maná; sin maná -> 0)
        Mago mago = new Mago("Lyra", 80, 2, 10.0, 15, 12);
        assertEquals(26, mago.calcularAtaque());
        assertEquals(5, mago.getMana());
        assertEquals(0, mago.calcularAtaque());
        assertEquals(5, mago.getMana());

        // Arquero: punteria + nivel = 14 + 4 = 18 (gasta 1 flecha; sin flechas -> 0)
        Arquero arquero = new Arquero("Kael", 85, 4, 15.0, 14, 1);
        assertEquals(18, arquero.calcularAtaque());
        assertEquals(0, arquero.getFlechas());
        assertEquals(0, arquero.calcularAtaque());

        // Enemigos: Dragón debe causar más daño que el Orco
        Orco orco = new Orco("Grom", 70, 2, 10, 5);
        Dragon dragon = new Dragon("Ignis", 180, 3, 15, 10);
        assertTrue(dragon.calcularAtaque() > orco.calcularAtaque());
    }

    @Test
    void testRecibirDanoYPocionLimitesVida() {
        Guerrero guerrero = new Guerrero("Thorin", 50, 2, 15.0, 10);
        Pocion pocion = new Pocion("Poción Grande", 1.5, 40);
        guerrero.getInventario().agregar(pocion);

        // Recibir daño parcial y usar poción sin exceder vidaMaxima
        guerrero.recibirDano(20);
        assertEquals(30, guerrero.getVidaActual());
        guerrero.usarObjeto(pocion);
        assertEquals(50, guerrero.getVidaActual());
        assertFalse(guerrero.getInventario().listarContenido().contains(pocion));

        // Recibir daño excesivo nunca deja la vida por debajo de 0
        guerrero.recibirDano(999);
        assertEquals(0, guerrero.getVidaActual());
        assertFalse(guerrero.estaVivo());
    }

    @Test
    void testSobrecargaAtacarPolimorfico() {
        Combatiente guerrero = new Guerrero("Thorin", 100, 2, 15.0, 10); // ataque = 14
        Combatiente orco = new Orco("Grom", 60, 1, 8, 4);

        int danoSimple = guerrero.atacar(orco);
        assertEquals(14, danoSimple);
        assertEquals(46, orco.getVidaActual());

        int danoConBonus = guerrero.atacar(orco, 6);
        assertEquals(20, danoConBonus);
        assertEquals(26, orco.getVidaActual());
    }
}
