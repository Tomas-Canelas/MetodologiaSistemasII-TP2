/** Subject (Sujeto): permite asignar y quitar observadores y notificarlos. */
public interface Sujeto {
    void agregarObservador(Observador o);
    void quitarObservador(Observador o);
    void notificarObservadores();
}
