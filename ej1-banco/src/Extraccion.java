/**
 * ConcreteStrategy: extracción de dinero.
 * Verifica saldo suficiente, valida el importe y debita el monto.
 */
public class Extraccion implements OperacionBancaria {
    private final Cuenta cuenta;

    public Extraccion(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public boolean ejecutar(double importe) {
        if (importe <= 0) {
            System.out.println("  [Extracción] Importe inválido: " + importe);
            return false;
        }
        if (!cuenta.tieneSaldoSuficiente(importe)) {
            System.out.println("  [Extracción] Saldo insuficiente en la cuenta " + cuenta.getNumero());
            return false;
        }
        cuenta.debitar(importe);
        System.out.printf("  [Extracción] Se debitaron $%.2f de la cuenta %s%n", importe, cuenta.getNumero());
        return true;
    }

    @Override
    public String getNombre() { return "Extracción"; }
}
