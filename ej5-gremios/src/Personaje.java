import java.time.LocalDate;

/** Product (Producto): interfaz común de los héroes que crean las fábricas. */
public abstract class Personaje {
    private final String nombre;
    private final String apodo;
    private final LocalDate fechaCreacion;

    protected Personaje(String nombre, String apodo, LocalDate fechaCreacion) {
        this.nombre = nombre;
        this.apodo = apodo;
        this.fechaCreacion = fechaCreacion;
    }

    public String getNombre() { return nombre; }
    public String getApodo() { return apodo; }
    public LocalDate getFechaCreacion() { return fechaCreacion; }

    public abstract String getTipo();
    public abstract String describirAtributos();

    @Override
    public String toString() {
        return String.format("%s \"%s\" [%s] creado el %s - %s",
                nombre, apodo, getTipo(), fechaCreacion, describirAtributos());
    }
}
