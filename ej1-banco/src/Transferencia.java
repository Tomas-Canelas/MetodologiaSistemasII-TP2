/**
 * ConcreteStrategy: transferencia entre cuentas.
 * Verifica saldo en la cuenta de origen, debita el importe y lo acredita en la cuenta de destino.
 */
public class Transferencia implements OperacionBancaria {
    private final Cuenta origen;
    private final Cuenta destino;

    public Transferencia(Cuenta origen, Cuenta destino) {
        this.origen = origen;
        this.destino = destino;
    }

    @Override
    public boolean ejecutar(double importe) {
        if (importe <= 0) {
            System.out.println("  [Transferencia] Importe inválido: " + importe);
            return false;
        }
        if (!origen.tieneSaldoSuficiente(importe)) {
            System.out.println("  [Transferencia] Saldo insuficiente en la cuenta de origen " + origen.getNumero());
            return false;
        }
        origen.debitar(importe);
        destino.acreditar(importe);
        System.out.printf("  [Transferencia] $%.2f de la cuenta %s a la cuenta %s%n",
                importe, origen.getNumero(), destino.getNumero());
        return true;
    }

    @Override
    public String getNombre() { return "Transferencia"; }
}
