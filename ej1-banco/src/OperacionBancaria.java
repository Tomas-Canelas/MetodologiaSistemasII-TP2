/**
 * Strategy: interfaz común a todas las operaciones bancarias.
 * El contexto (Transaccion) solo conoce esta interfaz.
 */
public interface OperacionBancaria {
    /** Ejecuta la secuencia de acciones propia de la operación. */
    boolean ejecutar(double importe);

    String getNombre();
}
