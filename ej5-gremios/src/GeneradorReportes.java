import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/** Clase del subsistema: arma los reportes de batalla. */
public class GeneradorReportes {

    public String reporteBatalla(Map<String, List<Personaje>> heroesPorGremio) {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE DE BATALLA - ").append(LocalDate.now()).append('\n');
        heroesPorGremio.forEach((gremio, heroes) -> {
            sb.append("Gremio ").append(gremio).append(" (").append(heroes.size()).append(" héroes)\n");
            heroes.forEach(h -> sb.append("   - ").append(h).append('\n'));
        });
        return sb.toString();
    }
}
