/** ConcreteClass (ClaseConcreta): implementa los pasos del combate de un guerrero. */
public class Guerrero extends Personaje {
    private final int fuerza;

    public Guerrero(String nombre, int fuerza) {
        super(nombre);
        this.fuerza = fuerza;
    }

    @Override
    protected void prepararEquipamiento() {
        System.out.println("  Prepara el arma.");
    }

    @Override
    protected void prepararApoyo() {
        System.out.println("  Equipa la armadura.");
    }

    @Override
    protected void posicionarse() {
        System.out.println("  Se acerca al enemigo.");
    }

    @Override
    protected int atacar() {
        System.out.println("  Ejecuta un ataque físico de " + fuerza + " puntos.");
        return fuerza;
    }
}
