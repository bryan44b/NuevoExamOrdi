package entidades;

public class Jugador {

    private String nombreUsuario;
    private Personaje personaje;

    public Jugador(String nombreUsuario) {
        // TODO: Inicializar nombreUsuario
    }

    public void controlar(Personaje p) {
        // TODO: Asignar el personaje controlado por el jugador
    }

    public Personaje getPersonaje() {
        return personaje;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }
}
