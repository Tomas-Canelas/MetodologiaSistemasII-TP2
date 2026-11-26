/**
 * Adapter: adapta TarjetaCredito a la interfaz MedioPago (adaptador de objetos, por composición).
 */
public class AdaptadorTarjetaCredito implements MedioPago {
    private final TarjetaCredito tarjeta;

    public AdaptadorTarjetaCredito(TarjetaCredito tarjeta) {
        this.tarjeta = tarjeta;
    }

    @Override
    public boolean pagar(Huesped huesped, double monto) {
        String numero = huesped.getNumeroTarjeta();
        if (!tarjeta.validarLimite(numero, monto)) {
            System.out.println("  [Adaptador] Límite insuficiente, no se autoriza el cargo");
            return false;
        }
        return tarjeta.autorizarCargo(numero, monto);
    }
}
