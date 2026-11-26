/**
 * Target (Objetivo): interfaz que espera la Reserva (cliente)
 * para pagar con cualquier medio.
 */
public interface MedioPago {
    boolean pagar(Huesped huesped, double monto);
}
