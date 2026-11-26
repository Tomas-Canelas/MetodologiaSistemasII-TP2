public class Personaje {
    private final String nombre;
    private final double daño;
    private final TipoHabilidad tipoHabilidad;

    public Personaje(String nombre, double daño, TipoHabilidad tipoHabilidad) {
        this.nombre = nombre;
        this.daño = daño;
        this.tipoHabilidad = tipoHabilidad;
    }

    /** Move Method: el cálculo que antes hacía Videojuego ahora vive en el objeto que tiene los datos. */
    public double calcularDañoEfectivo() {
        return tipoHabilidad.calcularDaño(daño);
    }

    public String getNombre() { return nombre; }
    public double getDaño() { return daño; }
    public TipoHabilidad getTipoHabilidad() { return tipoHabilidad; }
}
