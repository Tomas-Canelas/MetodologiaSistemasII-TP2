import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Clase del subsistema: consultas sobre los héroes registrados. */
public class BuscadorHeroes {

    public Optional<Guerrero> mejorGuerrero(List<Personaje> heroes) {
        return heroes.stream()
                .filter(h -> h instanceof Guerrero)
                .map(h -> (Guerrero) h)
                .max(Comparator.comparingInt(Guerrero::getPoderTotal));
    }
}
