public class Main {
    public static void main(String[] args) {
        Huesped huesped = new Huesped("María", "López", "maria.lopez@mail.com", "4509-1111-2222-3333");

        System.out.println("== Reserva pagada con tarjeta de crédito ==");
        new Reserva(huesped, 85000).pagarCon(new AdaptadorTarjetaCredito(new TarjetaCredito(100000)));

        System.out.println("\n== Reserva que supera el límite de la tarjeta ==");
        new Reserva(huesped, 150000).pagarCon(new AdaptadorTarjetaCredito(new TarjetaCredito(100000)));

        System.out.println("\n== Reserva pagada con billetera virtual ==");
        new Reserva(huesped, 150000).pagarCon(new AdaptadorBilleteraVirtual(new BilleteraVirtual()));
    }
}
