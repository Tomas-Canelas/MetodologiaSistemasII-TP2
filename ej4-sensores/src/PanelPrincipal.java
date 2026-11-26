import java.util.LinkedHashMap;
import java.util.Map;

/** Observador concreto: muestra los datos generales de todos los sensores. */
public class PanelPrincipal implements Observador {
    private final Map<String, String> ultimosValores = new LinkedHashMap<>();

    @Override
    public void actualizar(Sensor sensor) {
        String clave = sensor.getVariable() + " (" + sensor.getUbicacion() + ")";
        ultimosValores.put(clave, String.format("%.1f %s", sensor.getValor(), sensor.getUnidad()));
        System.out.println("  [Panel principal] " + ultimosValores);
    }
}
