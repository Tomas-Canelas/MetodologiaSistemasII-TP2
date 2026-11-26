import java.util.ArrayList;
import java.util.List;

/**
 * Sujeto concreto (base abstracta de todos los sensores).
 * Almacena el estado de interés (valor) y notifica a sus observadores cuando cambia.
 */
public abstract class Sensor implements Sujeto {
    private final String ubicacion;
    private final List<Observador> observadores = new ArrayList<>();
    private double valor;

    protected Sensor(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public void agregarObservador(Observador o) {
        if (!observadores.contains(o)) {
            observadores.add(o);
        }
    }

    @Override
    public void quitarObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificarObservadores() {
        for (Observador o : new ArrayList<>(observadores)) {
            o.actualizar(this);
        }
    }

    /** Cada vez que el sensor registra un nuevo valor, se notifica automáticamente. */
    public void registrarValor(double nuevoValor) {
        this.valor = nuevoValor;
        notificarObservadores();
    }

    public double getValor() { return valor; }
    public String getUbicacion() { return ubicacion; }

    public abstract String getVariable();
    public abstract String getUnidad();
}
