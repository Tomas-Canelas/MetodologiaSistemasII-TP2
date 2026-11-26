import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Observador concreto: imprime en consola cada cambio detectado. */
public class RegistroConsola implements Observador {
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Override
    public void actualizar(Sensor sensor) {
        System.out.printf("  [Consola %s] %s - %s = %.1f %s%n", LocalTime.now().format(HORA),
                sensor.getUbicacion(), sensor.getVariable(), sensor.getValor(), sensor.getUnidad());
    }
}
