import java.time.LocalDate;

/** ConcreteCreator (CreadorConcreto): sabe construir un Mago con su reserva de maná. */
public class FabricaMago extends FabricaPersonaje {
    private final int reservaMana;

    public FabricaMago(int reservaMana) {
        this.reservaMana = reservaMana;
    }

    @Override
    protected Personaje crearPersonaje(String nombre, String apodo, LocalDate fechaCreacion) {
        return new Mago(nombre, apodo, fechaCreacion, reservaMana);
    }
}
