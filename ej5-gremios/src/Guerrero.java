import java.time.LocalDate;

/** ConcreteProduct (ProductoConcreto). */
public class Guerrero extends Personaje {
    private final int poderAtaque;
    private int victorias;
    private final int bonoPorVictoria;

    public Guerrero(String nombre, String apodo, LocalDate fechaCreacion,
                    int poderAtaque, int victorias, int bonoPorVictoria) {
        super(nombre, apodo, fechaCreacion);
        this.poderAtaque = poderAtaque;
        this.victorias = victorias;
        this.bonoPorVictoria = bonoPorVictoria;
    }

    /** Poder total = poder de ataque + victorias x bono por victoria. */
    public int getPoderTotal() {
        return poderAtaque + victorias * bonoPorVictoria;
    }

    public void registrarVictoria() { victorias++; }

    public int getPoderAtaque() { return poderAtaque; }
    public int getVictorias() { return victorias; }
    public int getBonoPorVictoria() { return bonoPorVictoria; }

    @Override public String getTipo() { return "Guerrero"; }

    @Override
    public String describirAtributos() {
        return String.format("ataque %d, victorias %d, bono %d (poder total %d)",
                poderAtaque, victorias, bonoPorVictoria, getPoderTotal());
    }
}
