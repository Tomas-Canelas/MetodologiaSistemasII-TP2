/**
 * Cliente: un gremio recluta héroes y hace consultas siempre a través del
 * gestor central (fachada única), sin conocer las clases internas del sistema.
 */
public class Gremio {
    private final String nombre;

    public Gremio(String nombre) {
        this.nombre = nombre;
    }

    public void reclutarGuerrero(String nombre, String apodo, int poderAtaque, int victorias, int bono) {
        Personaje p = GestorHeroes.getInstancia().reclutarGuerrero(this.nombre, nombre, apodo, poderAtaque, victorias, bono);
        System.out.println("  " + this.nombre + " reclutó a " + p);
    }

    public void reclutarMago(String nombre, String apodo, int reservaMana) {
        Personaje p = GestorHeroes.getInstancia().reclutarMago(this.nombre, nombre, apodo, reservaMana);
        System.out.println("  " + this.nombre + " reclutó a " + p);
    }

    public String getNombre() { return nombre; }
}
