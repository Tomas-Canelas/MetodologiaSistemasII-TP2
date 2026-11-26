import java.time.LocalDate;

/**
 * Creator (Creador) del patrón Factory Method.
 * crear() usa el método de fabricación crearPersonaje(), que definen las subclases.
 * Quien pide un héroe solo conoce esta clase abstracta, no las clases concretas.
 */
public abstract class FabricaPersonaje {

    public Personaje crear(String nombre, String apodo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El héroe debe tener nombre");
        }
        return crearPersonaje(nombre, apodo, LocalDate.now());
    }

    /** Método de fabricación (factory method). */
    protected abstract Personaje crearPersonaje(String nombre, String apodo, LocalDate fechaCreacion);
}
