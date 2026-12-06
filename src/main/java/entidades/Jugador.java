package entidades;

public class Jugador {

    private String nombreUsuario;
    private Personaje personaje;

    public Jugador(String nombreUsuario) {
        if (nombreUsuario == null || nombreUsuario.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario no puede estar vacío.");
        }
        this.nombreUsuario = nombreUsuario;
    }

    public void controlar(Personaje p) {
        if (p == null) {
            throw new IllegalArgumentException("El personaje a controlar no puede ser nulo.");
        }
        this.personaje = p;
    }

    public Personaje getPersonaje() {
        return personaje;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }
}
