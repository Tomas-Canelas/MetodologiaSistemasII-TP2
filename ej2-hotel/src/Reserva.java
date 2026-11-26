/**
 * Cliente: la reserva paga a través de la interfaz MedioPago,
 * sin conocer qué medio concreto hay detrás.
 */
public class Reserva {
    private final Huesped huesped;
    private final double montoTotal;
    private boolean pagada;

    public Reserva(Huesped huesped, double montoTotal) {
        this.huesped = huesped;
        this.montoTotal = montoTotal;
    }

    public boolean pagarCon(MedioPago medio) {
        pagada = medio.pagar(huesped, montoTotal);
        System.out.println(pagada ? "  Reserva pagada." : "  No se pudo pagar la reserva.");
        return pagada;
    }

    public Huesped getHuesped() { return huesped; }
    public double getMontoTotal() { return montoTotal; }
    public boolean isPagada() { return pagada; }
}
