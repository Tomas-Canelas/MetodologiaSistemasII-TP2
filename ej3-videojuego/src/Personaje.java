/**
 * AbstractClass (ClaseAbstracta) del patrón Template Method.
 * Define el esqueleto del algoritmo de combate en el método plantilla pelear(),
 * que es final para que las subclases no puedan alterar el orden de los pasos.
 */
public abstract class Personaje {
    protected final String nombre;
    protected int vidaEnemigo;

    protected Personaje(String nombre) {
        this.nombre = nombre;
    }

    /** Método plantilla: esqueleto del combate. */
    public final void pelear(int vidaEnemigo) {
        this.vidaEnemigo = vidaEnemigo;
        System.out.println("--- " + nombre + " entra en combate ---");
        prepararEquipamiento();
        prepararApoyo();
        posicionarse();
        if (antesDeAtacar()) {      // hook
            int danio = atacar();
            this.vidaEnemigo -= danio;
        }
        evaluarResultado();
    }

    // Operaciones primitivas: cada subclase define su versión.
    protected abstract void prepararEquipamiento();
    protected abstract void prepararApoyo();
    protected abstract void posicionarse();
    protected abstract int atacar();

    // Paso común a todos los personajes (invariante del algoritmo).
    protected void evaluarResultado() {
        if (vidaEnemigo <= 0) {
            System.out.println("  " + nombre + " ganó el combate.");
        } else {
            System.out.println("  El enemigo sigue en pie con " + vidaEnemigo + " puntos de vida.");
        }
    }

    /**
     * Hook (operación de enganche): implementación por defecto que las subclases
     * PUEDEN redefinir. Por defecto el personaje siempre ataca.
     */
    protected boolean antesDeAtacar() {
        return true;
    }
}
