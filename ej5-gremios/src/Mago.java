import java.time.LocalDate;

/** ConcreteProduct (ProductoConcreto). */
public class Mago extends Personaje {
    private final int reservaMana;

    public Mago(String nombre, String apodo, LocalDate fechaCreacion, int reservaMana) {
        super(nombre, apodo, fechaCreacion);
        this.reservaMana = reservaMana;
    }

    public int getReservaMana() { return reservaMana; }

    @Override public String getTipo() { return "Mago"; }

    @Override
    public String describirAtributos() {
        return "reserva de maná " + reservaMana;
    }
}
