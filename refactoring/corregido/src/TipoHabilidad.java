/**
 * Strategy: cada tipo de habilidad sabe calcular su daño y describirse a sí mismo.
 * Reemplaza la pregunta "getClass() == HabilidadMagica.class" por polimorfismo.
 */
public interface TipoHabilidad {
    double calcularDaño(double dañoBase);

    String getNombre();

    String getDescripcion();
}
