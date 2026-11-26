// Código original del enunciado, transcripto tal cual (incluye los errores de sintaxis
// "double daño p..." , "temp p;" y "max daño;" a los que les falta el "=").
// Se conserva como referencia del "antes"; no compila.

public class Videojuego{

        public Personaje personaje ConMasDaño() {

        Personaje temp = null;

        double max= 0;

            for (Personaje p: personajes) {
                double daño p.getTipoHabilidad().calcularDaño (p.getDaño());
                if (daño > max) {
                    temp p;
                    max daño;
                }
            }
            return temp;
        }

        public void imprimirInfo(Personaje p) {

            System.out.println(p.getNombre() + "tiene como daño " + p.getDaño());

            if (p.getTipoHabilidad().getClass() == HabilidadMagica.class){
                System.out.println("Habilidad tipo habilidad mágica");
                System.out.println("Esta habilidad dobla tu fuerza");

            } else{
                System.out.println("Habilidad tipo habilidad Cuerpo a cuerpo");
                System.out.println("Este habilidad mantiene tu fuerza");
            }
        }
}
