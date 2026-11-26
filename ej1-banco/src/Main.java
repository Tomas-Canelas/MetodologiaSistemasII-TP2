public class Main {
    public static void main(String[] args) {
        Cuenta cuentaAna = new Cuenta("001-123", "Ana Pérez", 10000);
        Cuenta cuentaLuis = new Cuenta("002-456", "Luis Gómez", 2500);

        System.out.println("== Estado inicial ==");
        System.out.println(cuentaAna);
        System.out.println(cuentaLuis);

        System.out.println("\n== 1) Depósito ==");
        new Transaccion(new Deposito(cuentaAna), 1500).confirmar();

        System.out.println("\n== 2) Extracción con saldo insuficiente ==");
        new Transaccion(new Extraccion(cuentaLuis), 5000).confirmar();

        System.out.println("\n== 3) Se elige extracción y se cambia a transferencia antes de confirmar ==");
        Transaccion t = new Transaccion(new Extraccion(cuentaAna), 3000);
        t.setOperacion(new Transferencia(cuentaAna, cuentaLuis));
        t.confirmar();

        System.out.println("\n== Estado final ==");
        System.out.println(cuentaAna);
        System.out.println(cuentaLuis);
    }
}
