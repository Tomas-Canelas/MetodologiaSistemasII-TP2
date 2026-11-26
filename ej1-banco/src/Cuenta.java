/**
 * Cuenta bancaria del dominio. Conoce su saldo y sabe acreditar y debitar.
 */
public class Cuenta {
    private final String numero;
    private final String titular;
    private double saldo;

    public Cuenta(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public boolean tieneSaldoSuficiente(double importe) {
        return saldo >= importe;
    }

    public void acreditar(double importe) {
        saldo += importe;
    }

    public void debitar(double importe) {
        saldo -= importe;
    }

    public String getNumero() { return numero; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }

    @Override
    public String toString() {
        return String.format("Cuenta %s (%s) - saldo: $%.2f", numero, titular, saldo);
    }
}
