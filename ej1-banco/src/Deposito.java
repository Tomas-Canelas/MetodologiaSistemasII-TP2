/**
 * ConcreteStrategy: depósito de dinero.
 * Recibe el importe, verifica que sea válido y acredita el monto en la cuenta.
 */
public class Deposito implements OperacionBancaria {
    private final Cuenta cuenta;

    public Deposito(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public boolean ejecutar(double importe) {
        if (importe <= 0) {
            System.out.println("  [Depósito] Importe inválido: " + importe);
            return false;
        }
        cuenta.acreditar(importe);
        System.out.printf("  [Depósito] Se acreditaron $%.2f en la cuenta %s%n", importe, cuenta.getNumero());
        return true;
    }

    @Override
    public String getNombre() { return "Depósito"; }
}
