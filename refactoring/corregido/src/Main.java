public class Main {
    public static void main(String[] args) {
        Videojuego juego = new Videojuego();
        Personaje gandalf = new Personaje("Gandalf", 40, new HabilidadMagica());
        Personaje conan = new Personaje("Conan", 70, new HabilidadCuerpoACuerpo());
        juego.agregarPersonaje(gandalf);
        juego.agregarPersonaje(conan);

        juego.imprimirInfo(gandalf);
        System.out.println();
        juego.imprimirInfo(conan);
        System.out.println();
        System.out.println("Personaje con más daño: " + juego.personajeConMasDaño().getNombre());
    }
}
