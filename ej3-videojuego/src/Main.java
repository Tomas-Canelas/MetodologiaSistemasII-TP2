public class Main {
    public static void main(String[] args) {
        Personaje guerrero = new Guerrero("Thorin", 60);
        Personaje mago = new Mago("Merlín", 80, 40);

        guerrero.pelear(50);
        System.out.println();
        mago.pelear(100);
        System.out.println();
        mago.pelear(20); // ya no le alcanza el maná: el hook evita el ataque
    }
}
