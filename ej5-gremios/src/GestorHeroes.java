import java.util.Optional;

/**
 * Singleton + Facade.
 * - Singleton: existe una única instancia, a la que se accede con getInstancia().
 * - Facade: ofrece una interfaz simple (reclutar, consultar, reportar) y coordina
 *   internamente las fábricas, el registro, el buscador y el generador de reportes,
 *   para que los gremios no interactúen con cada uno de ellos.
 */
public final class GestorHeroes {
    private static GestorHeroes instancia;

    private final RegistroHeroes registro = new RegistroHeroes();
    private final BuscadorHeroes buscador = new BuscadorHeroes();
    private final GeneradorReportes reportes = new GeneradorReportes();

    /** Constructor privado: nadie fuera de la clase puede crear otra instancia. */
    private GestorHeroes() { }

    public static synchronized GestorHeroes getInstancia() {
        if (instancia == null) {
            instancia = new GestorHeroes();
        }
        return instancia;
    }

    /** Reclutamiento genérico: sirve para cualquier tipo de héroe futuro (nueva fábrica). */
    public Personaje reclutar(String gremio, FabricaPersonaje fabrica, String nombre, String apodo) {
        Personaje heroe = fabrica.crear(nombre, apodo);
        registro.registrar(gremio, heroe);
        return heroe;
    }

    public Personaje reclutarGuerrero(String gremio, String nombre, String apodo,
                                      int poderAtaque, int victorias, int bonoPorVictoria) {
        return reclutar(gremio, new FabricaGuerrero(poderAtaque, victorias, bonoPorVictoria), nombre, apodo);
    }

    public Personaje reclutarMago(String gremio, String nombre, String apodo, int reservaMana) {
        return reclutar(gremio, new FabricaMago(reservaMana), nombre, apodo);
    }

    public Optional<Guerrero> consultarMejorGuerrero() {
        return buscador.mejorGuerrero(registro.todos());
    }

    public String generarReporteBatalla() {
        return reportes.reporteBatalla(registro.porGremio());
    }
}
