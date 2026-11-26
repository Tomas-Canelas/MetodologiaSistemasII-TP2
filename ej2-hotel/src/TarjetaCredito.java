/**
 * Adaptee (clase existente, NO se puede modificar).
 * Su interfaz es incompatible con MedioPago: primero hay que validar el límite
 * y luego autorizar el cargo.
 */
public class TarjetaCredito {
    private final double limiteDisponible;

    public TarjetaCredito(double limiteDisponible) {
        this.limiteDisponible = limiteDisponible;
    }

    public boolean validarLimite(String numeroTarjeta, double monto) {
        System.out.println("  [TarjetaCredito] Validando límite de la tarjeta " + numeroTarjeta);
        return monto <= limiteDisponible;
    }

    public boolean autorizarCargo(String numeroTarjeta, double monto) {
        System.out.printf("  [TarjetaCredito] Cargo autorizado por $%.2f%n", monto);
        return true;
    }
}
