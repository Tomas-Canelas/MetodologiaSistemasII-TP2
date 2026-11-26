/**
 * Adapter: adapta BilleteraVirtual a la interfaz MedioPago (adaptador de objetos, por composición).
 */
public class AdaptadorBilleteraVirtual implements MedioPago {
    private final BilleteraVirtual billetera;

    public AdaptadorBilleteraVirtual(BilleteraVirtual billetera) {
        this.billetera = billetera;
    }

    @Override
    public boolean pagar(Huesped huesped, double monto) {
        return billetera.realizarPago(huesped.getEmail(), monto);
    }
}
