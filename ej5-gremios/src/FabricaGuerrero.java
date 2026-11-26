import java.time.LocalDate;

/** ConcreteCreator (CreadorConcreto): sabe construir un Guerrero con sus atributos específicos. */
public class FabricaGuerrero extends FabricaPersonaje {
    private final int poderAtaque;
    private final int victorias;
    private final int bonoPorVictoria;

    public FabricaGuerrero(int poderAtaque, int victorias, int bonoPorVictoria) {
        this.poderAtaque = poderAtaque;
        this.victorias = victorias;
        this.bonoPorVictoria = bonoPorVictoria;
    }

    @Override
    protected Personaje crearPersonaje(String nombre, String apodo, LocalDate fechaCreacion) {
        return new Guerrero(nombre, apodo, fechaCreacion, poderAtaque, victorias, bonoPorVictoria);
    }
}
