/**
 * Adaptee (clase existente, NO se puede modificar).
 * Paga directamente con el email del huésped y el monto total.
 */
public class BilleteraVirtual {
    public boolean realizarPago(String email, double monto) {
        System.out.printf("  [BilleteraVirtual] Pago de $%.2f realizado con la cuenta %s%n", monto, email);
        return true;
    }
}
