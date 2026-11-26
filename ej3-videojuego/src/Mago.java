/** ConcreteClass (ClaseConcreta): implementa los pasos del combate de un mago. */
public class Mago extends Personaje {
    private static final int COSTO_HECHIZO = 30;
    private final int poderMagico;
    private int mana;

    public Mago(String nombre, int poderMagico, int mana) {
        super(nombre);
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    @Override
    protected void prepararEquipamiento() {
        System.out.println("  Selecciona un hechizo.");
    }

    @Override
    protected void prepararApoyo() {
        System.out.println("  Prepara el bastón.");
    }

    @Override
    protected void posicionarse() {
        System.out.println("  Concentra energía mágica.");
    }

    /** Redefine el hook: el mago solo ataca si le alcanza el maná. */
    @Override
    protected boolean antesDeAtacar() {
        if (mana < COSTO_HECHIZO) {
            System.out.println("  No tiene maná suficiente para lanzar el hechizo.");
            return false;
        }
        return true;
    }

    @Override
    protected int atacar() {
        mana -= COSTO_HECHIZO;
        System.out.println("  Ejecuta un ataque mágico de " + poderMagico + " puntos (maná restante: " + mana + ").");
        return poderMagico;
    }
}
