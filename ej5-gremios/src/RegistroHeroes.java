import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Clase del subsistema: almacena los héroes reclutados por cada gremio. */
public class RegistroHeroes {
    private final Map<String, List<Personaje>> heroesPorGremio = new LinkedHashMap<>();

    public void registrar(String gremio, Personaje heroe) {
        heroesPorGremio.computeIfAbsent(gremio, g -> new ArrayList<>()).add(heroe);
    }

    public List<Personaje> todos() {
        List<Personaje> lista = new ArrayList<>();
        heroesPorGremio.values().forEach(lista::addAll);
        return lista;
    }

    public Map<String, List<Personaje>> porGremio() {
        return Collections.unmodifiableMap(heroesPorGremio);
    }
}
