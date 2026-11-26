import java.util.HashMap;
import java.util.Map;

/** Observador concreto: notifica cuando un valor supera el umbral configurado para su variable. */
public class PanelAlertas implements Observador {
    private final Map<String, Double> umbrales = new HashMap<>();

    public void definirUmbral(String variable, double umbral) {
        umbrales.put(variable, umbral);
    }

    @Override
    public void actualizar(Sensor sensor) {
        Double umbral = umbrales.get(sensor.getVariable());
        if (umbral != null && sensor.getValor() > umbral) {
            System.out.printf("  [Panel de alertas] ¡ALERTA! %s en %s: %.1f %s (umbral %.1f)%n",
                    sensor.getVariable(), sensor.getUbicacion(), sensor.getValor(), sensor.getUnidad(), umbral);
        }
    }
}
