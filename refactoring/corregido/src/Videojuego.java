import java.util.ArrayList;
import java.util.List;

public class Videojuego {
    private final List<Personaje> personajes = new ArrayList<>();

    public void agregarPersonaje(Personaje p) {
        personajes.add(p);
    }

    public Personaje personajeConMasDaño() {
        Personaje masFuerte = null;
        double maximo = 0;
        for (Personaje p : personajes) {
            double daño = p.calcularDañoEfectivo();
            if (daño > maximo) {
                masFuerte = p;
                maximo = daño;
            }
        }
        return masFuerte;
    }

    /** Ya no pregunta por la clase concreta: cada habilidad se describe sola (polimorfismo). */
    public void imprimirInfo(Personaje p) {
        TipoHabilidad habilidad = p.getTipoHabilidad();
        System.out.println(p.getNombre() + " tiene como daño " + p.getDaño());
        System.out.println("Habilidad tipo " + habilidad.getNombre());
        System.out.println(habilidad.getDescripcion());
    }
}
